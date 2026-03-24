package com.quickbite.service.impl;

import com.quickbite.entity.FoodItem;
import com.quickbite.entity.Restaurant;
import com.quickbite.repository.FoodItemRepository;
import com.quickbite.repository.RestaurantRepository;
import com.quickbite.service.FoodItemService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodItemServiceImpl implements FoodItemService {


    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Override
    public FoodItem addFoodItem(FoodItem foodItem,Long restaurantId) {
        //fetch restaurant first
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(()->new RuntimeException("restaurnat not found"));

        // set restaurant inside fooditem
        foodItem.setRestaurant(restaurant);

        //save fooditem
        return foodItemRepository.save(foodItem);

    }



    @Override
    public List<FoodItem> getAllFoodItem() {
        return foodItemRepository.findAll();
    }

    @Override
    public FoodItem getFoodItemById(Long id) {
        return foodItemRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Food item not found"));
    }

    @Override
    public List<FoodItem> getFoodItemByRestaurant(Long restaurantid) {

        return foodItemRepository.findByRestaurantId(restaurantid);
    }

    @Override
    @Transactional // 👈 Crucial: This commits the changes to the DB
    public FoodItem updateFoodItem(Long id, FoodItem updatedFoodItem) {
        // 1. Find the existing item from the DB
        FoodItem existingFoodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food Item not found with id: " + id));

        // 2. Update the fields with the new data from the request body
        existingFoodItem.setName(updatedFoodItem.getName());
        existingFoodItem.setPrice(updatedFoodItem.getPrice());
        existingFoodItem.setCategory(updatedFoodItem.getCategory());


        // 3. Optional: Update the restaurant if provided in the request
        if (updatedFoodItem.getRestaurant() != null) {
            existingFoodItem.setRestaurant(updatedFoodItem.getRestaurant());
        }

        // 4. Save the updated object back to the database
        return foodItemRepository.save(existingFoodItem);
    }
}
