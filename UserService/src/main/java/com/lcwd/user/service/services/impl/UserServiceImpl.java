package com.lcwd.user.service.services.impl;

import com.lcwd.user.service.entities.Hotel;
import com.lcwd.user.service.entities.Ratings;
import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.external.services.HotelService;
import com.lcwd.user.service.repositories.UserRepo;
import com.lcwd.user.service.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private RestTemplate restTemplate;

    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private HotelService hotelService;

    @Override
    public User saveUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepo.save(user);

    }

    @Override
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    @Override
    public User getUserById(String UserId) {
        User user = userRepo.findById(UserId).orElseThrow(()->new RuntimeException("User with given id is not found server!!"));
        
        // Get ratings as array of Ratings objects
        Ratings[] ratingsArray = restTemplate.getForObject("http://RatingService/ratings/users/"+user.getUserId(), Ratings[].class);
        logger.info("Ratings fetched: {}", ratingsArray);
        
        List<Ratings> ratingsList = List.of(ratingsArray).stream().map(rating -> {
            // Now you can use rating.getHotelId() because rating is of type Ratings
//            ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HotelService/hotels/"+ rating.getHotelId(), Hotel.class);
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
//            logger.info("Response status code: {}", forEntity.getStatusCode());
            
            // Set the hotel in the rating object
            rating.setHotel(hotel);
            return rating;
        }).toList();
        
        user.setRatings(ratingsList);
        return user;
    }
}
