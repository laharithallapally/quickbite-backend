package com.quickbite.service;


import com.quickbite.dto.CartRequest;
import com.quickbite.entity.Cart;
import com.quickbite.entity.CartItem;

public interface CartService {
    Cart getCartByUserId(Long userId);


    Cart removeItemFromCart(Long userId, Long cartItemId);

    Cart updateItemQuantity(Long userId, Long cartItemId, Integer quantity);

    void clearCart(Long userId);


    Cart addItemToCart(CartRequest cartRequest);
}
