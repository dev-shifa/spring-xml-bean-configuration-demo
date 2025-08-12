
package springboot.project;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import springboot.project.bean.UserConfig;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AppTest {
    @Autowired
    private ApplicationContext context;

    @Test
    void contextLoads() {
        // Test that the application context loads successfully
        assertNotNull(context);
    }

    @Test
    void userConfigBeanExists() {
        // Test that we can get the UserConfig bean
        UserConfig config = context.getBean("userConfigBean", UserConfig.class);
        assertNotNull(config, "UserConfig bean should exist");
    }
}