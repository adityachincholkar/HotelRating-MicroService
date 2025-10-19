package com.lcwd.rating.controllers;

import com.lcwd.rating.entities.Rating;
import com.lcwd.rating.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping
    public ResponseEntity<Rating> create(@RequestBody Rating rating){
        Rating rating1 = ratingService.createRatings(rating);
        return new ResponseEntity<>(rating1, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Rating>> getAllRatings(){
        List<Rating> ratings = ratingService.getRatings();
        return new ResponseEntity<>(ratings,HttpStatus.OK);
    }

    @GetMapping("users/{userId}")
    public ResponseEntity<List<Rating>> getAllByUserId(@PathVariable  String userId){
        List<Rating> ratings = ratingService.getRatingByUserId(userId);
        return new ResponseEntity<>(ratings,HttpStatus.OK);
    }

    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getAllHotelId(@PathVariable String hotelId){
        List<Rating> ratings = ratingService.getRatingByHotel(hotelId);
        return new ResponseEntity<>(ratings,HttpStatus.OK);
    }


}
