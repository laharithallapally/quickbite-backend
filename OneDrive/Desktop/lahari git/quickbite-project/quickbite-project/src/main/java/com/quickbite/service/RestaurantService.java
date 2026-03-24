package com.quickbite.service;

import com.quickbite.entity.Restaurant;

import java.util.List;
import java.util.Optional;

public interface RestaurantService  {

    Restaurant saveRestaurant(Restaurant restaurant);
    List<Restaurant> getAllRestaurants();
    Restaurant getRestaurantById(Long id);
    Optional<Restaurant> deleteRestaurant();

}
