package org.acme.microservicecamel.controller;

import org.acme.microservicecamel.model.Order;
import org.acme.microservicecamel.processor.OrderValidationProcessor;
import org.acme.microservicecamel.services.impl.OrderServiceImp;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class OrderRoute extends RouteBuilder{


    @Autowired
    private OrderServiceImp orderServiceImp;

    @Autowired
    private OrderValidationProcessor orderValidationProcessor;

    @Override
    public void configure() throws Exception{

        rest("/orders")                                    //ruta base REST
                .post()                                         //metodo POST
                    .type(Order.class)                          //tipo de entrada esperada (deserializacion)
                    .to("direct:processOrder")              //Redirigi a la ruta interna camel
                .get()
                    .produces("aplication/json")      //Formato de respuesta JSON
                    .to("direct:getAllOrders");             //redirige a ruta interna camel

        rest("/orders")
                .get("/{id}")                                   //ruta GET con parametro path variable {id}
                        .produces("application/json")   //Formato de respuesta JSON
                        .to("direct:getOrderByID");         //redirige a ruta interna camel

        rest("/orders")
                .delete("/{id}")                            //metodo DELETE con path variable {id}
                .to("direct:deleteOrderById");                  //Redirige a ruta interna camel





/*
*
* RUTAS INTERNAS CAMEL
*
* */

        //Process Order
        //componente que permite recibir y guardar la orden
        from("direct:processOrder")
                .routeId("process-order")                           //ID de ruta
                .log("Order received: ${body}")                     //Log que muestra el cuerpo de orden
                .process(orderValidationProcessor)                  //Validar orden
                .bean(orderServiceImp, "processOrder")       //Llama a servicio para guardar orden
                .log("Process finished");                           // Log de finalizacion

        //getALlOrders
        //componente que permite obtener todas las ordenes registradas en BD
        from("direct:getAllOrders")
                .routeId("get-all-orders")                          //ID de ruta
                .log("Checking all orders")                         //Log de inicio
                .bean(orderServiceImp, "getAllOrders")       //Llamado a servicio para obtener lista de ordenes
                .log("Orders obtained: ${body}");                   //Log de finalizacion


        //getOrderByID
        //componente que permite obtener una orden mediante su ID
        from("direct:getOrderByID")
                .routeId("get-order-by-id")                         //ID de ruta
                .log("Checking order: ${header.id}")                //Log de inicio
                .bean(orderServiceImp, "getOrderById(${header.id})") //Llamado a metodo con el id del header
                .log("Order obtained: ${body}");                    //Log de finalziacion

        //deleteOrderById
        //componente que elimando el registo de una orden mediante id
        from("direct:deleteOrderById")
                .routeId("delete-order-by-id")                      //ID de ruta
                .log("Deleting order: ${header.id}")                //Log de inicio
                .bean(orderServiceImp, "deleteOrderById(${header.id})") //Llamado a servicio de delete con id del header
                .setBody(constant("Order deleted"))             //Respuesta de servicio para test
                .log("Order deleted");                                //Log final
    }

}
