package com.quickbite.service.impl;

import com.quickbite.entity.Restaurant;
import com.quickbite.repository.RestaurantRepository;
import com.quickbite.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Override
    public Restaurant saveRestaurant(Restaurant restaurant) {
       return restaurantRepository.save(restaurant);

    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id).orElseThrow(()->new RuntimeException("restaurant not found :"+id));
    }

    @Override
    public  Optional<Restaurant> deleteRestaurant() {
        return  null;
    }
}
