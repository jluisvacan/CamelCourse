package org.acme.microservicecamel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

/**
 * Main class that boot the Camel application
 */
@SpringBootApplication
@ServletComponentScan
public class OrderApplication {

    public static void main(String[] args) throws Exception {

        SpringApplication.run(OrderApplication.class, args);
    }

}
