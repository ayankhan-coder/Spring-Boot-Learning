package in.coderArmy.learning.lecture7.beanlifecycle.awareinterfaces;

import in.coderArmy.learning.lecture7.beanlifecycle.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);

    }
}
