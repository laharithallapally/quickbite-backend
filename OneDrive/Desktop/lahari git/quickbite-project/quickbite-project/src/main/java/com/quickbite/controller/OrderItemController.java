package com.quickbite.controller;

import com.quickbite.dto.OrderItemRequest;
import com.quickbite.entity.OrderItem;
import com.quickbite.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orderitems")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    @PostMapping
    public ResponseEntity<OrderItem>  addOrderItem(@RequestBody OrderItemRequest orderItemRequest){
         OrderItem savedItem =orderItemService.addOrderItem(orderItemRequest);
         return ResponseEntity.ok(savedItem);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable Long id) {
        OrderItem item = orderItemService.getOrderItemById(id);
        return ResponseEntity.ok(item);
    }

    // 3️⃣ Get All Order Items By Order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<OrderItem>> getOrderItemsByOrderId(@PathVariable Long orderId) {
        List<OrderItem> items = orderItemService.getOrderItemsByOrderId(orderId);
        return ResponseEntity.ok(items);
    }

    // 4️⃣ Update Order Item
    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> updateOrderItem(
            @PathVariable Long id,
            @RequestBody OrderItem orderItem) {

        OrderItem updatedItem = orderItemService.updateOrderItem(id, orderItem);
        return ResponseEntity.ok(updatedItem);
    }

    // 5️⃣ Calculate Total Amount for an Order
    @GetMapping("/total/{orderId}")
    public ResponseEntity<Double> calculateTotalAmount(@PathVariable Long orderId) {
        Double total = orderItemService.calculateTotalAmount(orderId);
        return ResponseEntity.ok(total);
    }

}
