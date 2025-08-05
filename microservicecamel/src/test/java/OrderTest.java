import org.acme.microservicecamel.OrderApplication;
import org.acme.microservicecamel.model.Order;
import org.acme.microservicecamel.services.impl.OrderServiceImp;
import org.apache.camel.test.spring.junit5.CamelSpringBootTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;


@CamelSpringBootTest
@SpringBootTest(classes = OrderApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class OrderTest {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @MockitoBean(name = "orderServiceImp")
    private OrderServiceImp orderServiceImpl;

    private Order mockOrder;

    private Long OrderIdTest = 10L;

    private String responseDeleted = "Order deleted";

    @BeforeEach
    void setUpOrder() {
        mockOrder = new Order(10L, "Cliente Prueba", 1.0);

        //Simular retorno de mock
        Mockito.when(orderServiceImpl.getOrderById(OrderIdTest)).thenReturn(mockOrder);
    }

    //Orden simulada de metodo getAllOrders
    @Test
    public void getAllOrdersTest() throws Exception{
        //Json de entrada
        String orderJson = """
        {
        "customer": "Luis",
        "amount": 999
        }""";

        //Creacion de headers usados para peticion POST
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> request = new HttpEntity<>(orderJson, headers);

        //Peticion POST
        ResponseEntity<String> response = testRestTemplate.postForEntity("/api/orders", request, String.class);

        //Validar la invocacion del servicio
        assertEquals(HttpStatus.OK, response.getStatusCode());

    }

    @Test
    void getOrderByIdTest() {

        //Peticion GET
        ResponseEntity<String> response = testRestTemplate.getForEntity("/api/orders/" + OrderIdTest, String.class);

        //Validar respuesta
        assertEquals(HttpStatus.OK, response.getStatusCode());


    }

    @Test
    void testDeleteOrderById() {
        //Peticion DELETE
        ResponseEntity<String> response = testRestTemplate.exchange(
                "/api/orders/" + OrderIdTest, HttpMethod.DELETE, null, String.class
        );

        //Validar respuesta 200 de servicio
        assertEquals(HttpStatus.OK, response.getStatusCode());

        //Limpiar respuesta de comillas
        String cleanBody = response.getBody().replace("\"","");

        //Validar respuesta de servicio
        assertEquals("Order deleted", cleanBody);

    }



}
