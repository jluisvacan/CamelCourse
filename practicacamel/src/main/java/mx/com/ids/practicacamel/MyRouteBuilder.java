package mx.com.ids.practicacamel;

import org.apache.camel.Message;
import org.apache.camel.builder.RouteBuilder;

import java.util.Objects;

public class MyRouteBuilder extends RouteBuilder{

    private int index;
    private static final Object[] OBJECTS = new Object[]{
            "A String",
            new Integer(1),
            new Double(1.0),
            new Boolean(true)
    };

    @Override
    public void configure() throws Exception{
        /*
            Estructura
            from("componente:nombreX?parametros");
        */

        //Imprime en log cada 1s
        from("timer:myTimer?period=1s")
                .log("Hola mundo...");

        // Imprime en log cada 3s
        from("timer:otherTimer?period=3s")
                .log("Hola mundo desde otro timer disparado cada 3 segundos")
                .to("direct:ruta1")
                .end();

        // Coneccion a ruta1
        from("direct:ruta1")
                .log("Procesando ruta 1")
                .end();

        /*
            Imprime cada 1s en log el tipo de Objeto (Integer, Double o Boolean) que se procesa
         */
        from("timer:simple?period=1s")
                .process()
                    .message(m -> m.setHeader("index", index++ % 4))
                .transform()
                    .message(this::randomBody)
                .choice()
                    .when()
                        .body(String.class::isInstance)
                        .log("Got a String body")
                    .when()
                        .body(Integer.class::isInstance)
                        .log("Got a Integer body")
                    .when()
                        .body(Double.class::isInstance)
                        .log("Got a Double body");
    }

    /*
        Crea un objeto con variable del tipo Integer, Double o Boolean
     */
    private Object randomBody(Message m){

        return OBJECTS[m.getHeader("index", Integer.class)];
    }

}
