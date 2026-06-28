package com.example.smart_order_processing.service;

import com.example.smart_order_processing.dto.OrderRequest;
import com.example.smart_order_processing.entity.Order;
import com.example.smart_order_processing.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public Order processOrder(OrderRequest request) {

        Order order = new Order();

        order.setCustomerName(request.getCustomerName());
        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());

        double total = request.getQuantity() * request.getPrice();

        double discount = calculateDiscount(total);

        order.setDiscount(discount);

        order.setFinalAmount(total - discount);

        if(checkInventory(request.getProductName(), request.getQuantity())) {
            order.setStatus("APPROVED");
        }
        else{
            order.setStatus("OUT_OF_STOCK");
        }

        return repository.save(order);
    }

    private boolean checkInventory(String product,int qty){

        return qty <= 10;
    }

    private double calculateDiscount(double total){

        if(total>1000)
            return total*0.15;

        if(total>500)
            return total*0.10;

        return 0;
    }
}
