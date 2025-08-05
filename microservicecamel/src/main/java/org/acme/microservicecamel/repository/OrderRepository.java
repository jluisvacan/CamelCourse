package org.acme.microservicecamel.repository;

import org.acme.microservicecamel.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
