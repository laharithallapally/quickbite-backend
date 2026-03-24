package com.quickbite.service;

import com.quickbite.dto.OrderItemRequest;
import com.quickbite.entity.OrderItem;

import java.util.List;

public interface OrderItemService {
    OrderItem addOrderItem(OrderItemRequest request);
    OrderItem getOrderItemById(Long id);
    List<OrderItem> getOrderItemsByOrderId(Long id);
    OrderItem updateOrderItem(Long id,OrderItem orderItem);


    Double calculateTotalAmount(Long orderId);


}
