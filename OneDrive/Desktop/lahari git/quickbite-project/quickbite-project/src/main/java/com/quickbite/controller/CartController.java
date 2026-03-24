package com.quickbite.controller;

import com.quickbite.dto.CartRequest;
import com.quickbite.entity.Cart;
import com.quickbite.entity.CartItem;
import com.quickbite.secuirty.CustomUserDetails;
import com.quickbite.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("/my-cart")
    public ResponseEntity<Cart> getMyCart(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(cartService.getCartByUserId(userDetails.getUserId()));
    }

    @PostMapping("/add")
    public ResponseEntity<Cart> addItem(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody CartRequest cartRequest // 👈 Use CartRequest here, NOT CartItem
    ) {
        // 1. Manually set the UserId from the Security Principal for safety
        cartRequest.setUserId(userDetails.getUserId());

        // 2. Pass the OBJECT (cartRequest), not the CLASS (CartRequest)
        return ResponseEntity.ok(cartService.addItemToCart(cartRequest));
    }
}
