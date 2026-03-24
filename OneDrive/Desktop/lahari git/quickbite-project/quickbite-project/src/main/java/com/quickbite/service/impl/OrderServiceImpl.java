package com.quickbite.service.impl;

import com.quickbite.dto.OrderRequest;
import com.quickbite.entity.*;
import com.quickbite.repository.*;
import com.quickbite.service.OrderService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    @Transactional
    public Order saveOrder(OrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()->new RuntimeException(("user not found")));

        Restaurant restaurant = restaurantRepository.findById(request.getRestaurantId())
                .orElseThrow(()-> new RuntimeException("restaurant not found"));

        // 1. Fetch the user's current cart
        Cart cart = cartRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        // 2. Build the Order using the cart's existing total
        Order order = Order.builder()
                .user(user)
                .restaurant(restaurant)
                .totalAmount(cart.getTotalAmount()) // This fixes the 0.0 issue
                .status("PLACED")
                .deliveryAddress(request.getDeliveryAddress())
                .build();

        Order savedOrder = orderRepository.save(order);

        // 4. Move items from Cart to OrderItem table
        List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getId());

        for (CartItem item : cartItems) {
            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .foodItem(item.getFoodItem())
                    .quantity(item.getQuantity())
                    .price(item.getPrice())
                    .build();
            orderItemRepository.save(orderItem);
        }

        // 3. Move items from Cart to OrderItem table
        // (Ensure your logic here sets the order_id for each item)

        return savedOrder;
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return  orderRepository.findById(id).orElseThrow(()->new RuntimeException("order not found with id:" +id));
    }



    @Override
    public void deleteOrder(Long id) {

    }
}
