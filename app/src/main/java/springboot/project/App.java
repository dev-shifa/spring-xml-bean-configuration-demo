
package springboot.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import springboot.project.bean.UserConfig;

@SpringBootApplication
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);

        // Load the XML config
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Fetch the bean
        UserConfig config = (UserConfig) context.getBean("userConfigBean");
    }
}