import mx.com.ids.practicacamel.MyRouteBuilder;
import org.apache.camel.EndpointInject;
import org.apache.camel.component.mock.MockEndpoint;
import org.apache.camel.test.spring.junit5.CamelSpringBootTest;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.test.annotation.DirtiesContext;

@CamelSpringBootTest
@SpringBootTest(classes = MyRouteBuilder.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class MyRouteBuilderTest {

    @EndpointInject("mock:resultado")
    private MockEndpoint mockEndpoint;

    @Test
    public void configureTest() throws Exception {

    }
}
