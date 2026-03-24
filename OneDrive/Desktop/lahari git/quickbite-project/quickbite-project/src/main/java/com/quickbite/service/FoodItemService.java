package com.quickbite.service;

import com.quickbite.entity.FoodItem;

import java.util.List;

public interface FoodItemService {

    FoodItem addFoodItem(FoodItem foodItem,Long restaurantId);
    List<FoodItem> getAllFoodItem();
    FoodItem getFoodItemById(Long id);
    List<FoodItem> getFoodItemByRestaurant(Long restaurantid);

    FoodItem updateFoodItem(Long id, FoodItem foodItem);
}
