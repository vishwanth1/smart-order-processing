package com.example.smart_order_processing.controller;

import com.example.smart_order_processing.dto.OrderRequest;
import com.example.smart_order_processing.entity.Order;
import com.example.smart_order_processing.repository.OrderRepository;
import com.example.smart_order_processing.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    private final OrderRepository repository;

    public OrderController(OrderService service,
                           OrderRepository repository) {

        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request){

        //TODO return created Order
    }

    @GetMapping
    public List<Order> getOrders(){

        //TODO return list of orders
    }

}
