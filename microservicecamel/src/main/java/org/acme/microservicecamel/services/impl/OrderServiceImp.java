package org.acme.microservicecamel.services.impl;

import org.acme.microservicecamel.model.Order;
import org.acme.microservicecamel.repository.OrderRepository;
import org.acme.microservicecamel.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("orderServiceImp")
public class OrderServiceImp implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public void processOrder(Order order){

        System.out.println("Processing customer order: " + order.getCustomer());

        saveOrder(order);
    }

    @Override
    public Order saveOrder(Order order){
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }


    public Order getOrderById(Long id) {
        Order order = orderRepository.findById(id).orElseThrow( () -> new RuntimeException("Order not found: " + id));
        //return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found: " + id));
        System.out.println("DEBUG >>>> Returning order: " + order);
        return order;
    }


    public void deleteOrderById(Long id) {
        orderRepository.deleteById(id);
    }




}
