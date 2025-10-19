package com.lcwd.user.service.controller;

import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.services.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;

@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;



    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User createdUser = userService.saveUser(user);
        return new ResponseEntity<User>(createdUser,HttpStatus.CREATED );

    }



    int count = 0;
    @GetMapping("/{userId}")
//    @CircuitBreaker(name = "ratingHotelBreaker" , fallbackMethod = "ratingHotelFallback")
    @RateLimiter(name = "ratingHotelService", fallbackMethod = "ratingHotelFallback")
    public ResponseEntity<User> getUser(@PathVariable String userId){
        User user = userService.getUserById(userId);
        logger.info("retry count: {}" , count);
        count++;
        return new ResponseEntity<User>(user, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> users = userService.getAllUsers();
        return new ResponseEntity<List<User>>(users,HttpStatus.OK);
    }


    // Creating fallback method for circuitbreaker
    public ResponseEntity<User> ratingHotelFallback(String userId , Exception ex) {
        logger.warn("Rate limit triggered for userId={}, returning 429. Reason: {}", userId, ex.getMessage());
        // Return 429 Too Many Requests so JMeter can see rejections
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).build();
    }
}

