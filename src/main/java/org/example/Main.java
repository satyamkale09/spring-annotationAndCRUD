package org.example;

import org.example.config.AppConfig;
import org.example.controller.UserController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserController userController = context.getBean(UserController.class);
        userController.CreateUser("Alice");
        userController.CreateUser("Ram");
        userController.CreateUser("Harish");
        userController.findAll();

        context.close();
    }
}