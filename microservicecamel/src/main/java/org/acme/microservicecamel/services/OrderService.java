package org.acme.microservicecamel.services;

import org.acme.microservicecamel.model.Order;

import java.util.List;

public interface OrderService {

    void processOrder(Order order);
    Order saveOrder(Order order);
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    void  deleteOrderById(Long id);
}
