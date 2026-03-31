import com.example.Main;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

@SpringBootTest(classes = Main.class)
public class DiscoveryTest {

    @Resource
    DiscoveryClient discoveryClient;

    @Test
    void discoveryClintTest() {

        for (String service : discoveryClient.getServices()) {
            System.out.println("service:" + service);
            List<ServiceInstance> instances22 = discoveryClient.getInstances("services-product");
            List<ServiceInstance> instances = discoveryClient.getInstances(service);
            instances.forEach(instance -> {
                System.out.println("instance:" + instance.getHost() + ":" + instance.getPort());
            });
        }


    }

}
