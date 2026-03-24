package com.quickbite.service.impl;

import com.quickbite.dto.CartRequest;
import com.quickbite.entity.Cart;
import com.quickbite.entity.CartItem;
import com.quickbite.entity.FoodItem;
import com.quickbite.entity.User;
import com.quickbite.repository.CartRepository;
import com.quickbite.repository.FoodItemRepository; // Added this
import com.quickbite.repository.UserRepository;
import com.quickbite.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private FoodItemRepository foodItemRepository; // 1. Added Repository to fetch food items

    @Override
    public Cart getCartByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        return cartRepository.findByUserId(userId).orElseGet(() -> {
            Cart cart = new Cart();
            cart.setUser(user);
            cart.setTotalAmount(0.0);
            return cartRepository.save(cart);
        });
    }

    @Override
    public Cart removeItemFromCart(Long userId, Long cartItemId) {
        return null;
    }

    @Override
    public Cart updateItemQuantity(Long userId, Long cartItemId, Integer quantity) {
        return null;
    }

    @Override
    public void clearCart(Long userId) {

    }

    @Override
    @Transactional // 2. Added Transactional to ensure DB consistency
    public Cart addItemToCart(CartRequest cartRequest) {
        Cart cart = getCartByUserId(cartRequest.getUserId());

        // 3. Logic Fix: Filter by FoodItem ID, not CartItem ID
        Optional<CartItem> existingItem = cart.getCartItems().stream()
                .filter(item -> item.getFoodItem() != null &&
                        item.getFoodItem().getId().equals(cartRequest.getFoodItemId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + cartRequest.getQuantity());
        } else {
            // 4. Fetch the actual FoodItem object from the DB
            FoodItem food = foodItemRepository.findById(cartRequest.getFoodItemId())
                    .orElseThrow(() -> new RuntimeException("Food Item not found: " + cartRequest.getFoodItemId()));

            CartItem newItem = new CartItem();
            newItem.setFoodItem(food); // Set the retrieved food object
            newItem.setCart(cart);
            newItem.setQuantity(cartRequest.getQuantity());

            cart.getCartItems().add(newItem);
        }

        // 5. Recalculate total amount before saving (Optional but recommended)
        double total = cart.getCartItems().stream()
                .filter(cartItem -> cartItem.getFoodItem()!= null)
                .mapToDouble(item -> item.getFoodItem().getPrice() * item.getQuantity())
                .sum();
        cart.setTotalAmount(total);

        return cartRepository.save(cart);
    }

    // ... Other methods (removeItemFromCart, etc.)
}