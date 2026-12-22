package config;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringXmlDemo {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("applicationContext.xml")) {
            System.out.println("Spring XML context loaded.");
            System.out.println("Bean definitions: " + context.getBeanDefinitionCount());
        }
    }
}
