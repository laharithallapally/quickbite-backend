package com.quickbite.controller;

import com.quickbite.entity.FoodItem;
import com.quickbite.service.FoodItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fooditems")
public class FoodItemController {

    @Autowired
    private FoodItemService foodItemService;

    @GetMapping
    public ResponseEntity<List<FoodItem>> getAllFoodItems() {
        List<FoodItem> foodItems = foodItemService.getAllFoodItem();
        return ResponseEntity.ok(foodItems);
    }

    // 2️⃣ Get a food item by ID
    @GetMapping("/{id}")
    public ResponseEntity<FoodItem> getFoodItemById(@PathVariable Long id) {
        FoodItem foodItem = foodItemService.getFoodItemById(id);
        return ResponseEntity.ok(foodItem);
    }

    // 3️⃣ Get all food items for a specific restaurant
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<FoodItem>> getFoodItemsByRestaurant(@PathVariable Long restaurantId) {
        List<FoodItem> foodItems = foodItemService.getFoodItemByRestaurant(restaurantId);
        return ResponseEntity.ok(foodItems);
    }

    // 4️⃣ Add a new food item for a restaurant
    @PostMapping("/restaurant/{restaurantId}")
    public ResponseEntity<FoodItem> addFoodItem(@RequestBody FoodItem foodItem,
                                                @PathVariable Long restaurantId) {
        FoodItem savedFoodItem = foodItemService.addFoodItem(foodItem, restaurantId);
        return ResponseEntity.ok(savedFoodItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodItem> updateFoodItem(@PathVariable Long id, @RequestBody FoodItem foodItem) {
        // Your service logic should find id 2 and update it with the body data
        return ResponseEntity.ok(foodItemService.updateFoodItem(id, foodItem));
    }

}
