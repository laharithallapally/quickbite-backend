package com.quickbite.service.impl;

import com.quickbite.dto.OrderItemRequest;
import com.quickbite.entity.FoodItem;
import com.quickbite.entity.Order;
import com.quickbite.entity.OrderItem;
import com.quickbite.repository.FoodItemRepository;
import com.quickbite.repository.OrderItemRepository;
import com.quickbite.repository.OrderRepository;
import com.quickbite.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public OrderItem addOrderItem(OrderItemRequest  request) {

        // 1️⃣ Fetch Order from DB
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // 2️⃣ Fetch FoodItem from DB
        FoodItem foodItem = foodItemRepository.findById(request.getFoodItemId())
                .orElseThrow(() -> new RuntimeException("FoodItem not found"));

        // 3️⃣ Create new OrderItem entity
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setFoodItem(foodItem);
        orderItem.setQuantity(request.getQuantity());

        // 4️⃣ Auto calculate price
        orderItem.setPrice(request.getQuantity() * foodItem.getPrice());

        // 5️⃣ Save
        return orderItemRepository.save(orderItem);
    }

    @Override
    public OrderItem getOrderItemById(Long id) {
        return orderItemRepository.findById(id)
                .orElseThrow(()->new RuntimeException("orderItem not found :"+ id));
    }

    @Override
    public List<OrderItem> getOrderItemsByOrderId(Long orderId) {
        return orderItemRepository.findByOrderId(orderId);
    }

    @Override
    public OrderItem updateOrderItem(Long id, OrderItem orderItem) {
        OrderItem existing = getOrderItemById(id);
        //update fooditem and quantity
    existing.setFoodItem(orderItem.getFoodItem());
    existing.setQuantity(orderItem.getQuantity());
    //recalulate price
        existing.setPrice(orderItem.getQuantity()*orderItem.getFoodItem().getPrice());
        return orderItemRepository.save(existing);
    }

    @Override
    public Double calculateTotalAmount(Long orderId) {
        List<OrderItem> items = getOrderItemsByOrderId(orderId);
        return items.stream()
                .mapToDouble(OrderItem::getPrice)
                .sum();

    }



}
