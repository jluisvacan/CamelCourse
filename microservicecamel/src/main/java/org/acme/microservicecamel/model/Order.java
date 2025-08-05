package org.acme.microservicecamel.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_ID")
    private Long orderID;
    @Column(name = "CUSTOMER")
    private String customer;
    @Column(name = "AMOUNT")
    private double amount;
}
