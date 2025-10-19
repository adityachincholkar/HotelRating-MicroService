package com.lcwd.rating.services;

import com.lcwd.rating.entities.Rating;

import java.util.List;


public interface RatingService {

    Rating createRatings(Rating rating);

    List<Rating> getRatings();

    List<Rating> getRatingByUserId(String userId);

    List<Rating> getRatingByHotel(String hotelId);
}
