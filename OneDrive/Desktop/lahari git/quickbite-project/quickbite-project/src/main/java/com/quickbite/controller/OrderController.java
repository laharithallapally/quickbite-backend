package com.quickbite.controller;

import com.quickbite.dto.OrderRequest;
import com.quickbite.entity.Order;
import com.quickbite.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrders(@RequestBody OrderRequest request){
     Order orders =orderService.saveOrder(request);
     return ResponseEntity.status(HttpStatus.CREATED).body(orders);

    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders(){
      List<Order> orderList  =orderService.getAllOrders();
      return  new ResponseEntity<>(orderList,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id){
        Order orders = orderService.getOrderById(id);
        return new ResponseEntity<>(orders,HttpStatus.OK);
    }


}
