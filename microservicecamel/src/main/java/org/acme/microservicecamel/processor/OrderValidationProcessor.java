package org.acme.microservicecamel.processor;

import org.acme.microservicecamel.model.Order;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

@Component
public class OrderValidationProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception{
        Order order = exchange.getIn().getBody(Order.class);

        if (order.getCustomer() == null || order.getCustomer().isBlank()) {
            throw new IllegalArgumentException("Customer is required");
        }

        if (order.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount mus be grater than 0");
        }
    }
}
