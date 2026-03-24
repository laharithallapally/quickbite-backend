package com.quickbite.service;

import com.quickbite.dto.OrderRequest;
import com.quickbite.entity.Order;

import java.util.List;

public interface OrderService {
    Order saveOrder(OrderRequest request);
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    void deleteOrder(Long id);

}
