package com.webm.app.ioccontainer;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
  public static void main(String[] args) {

    // Create Spring container (ApplicationContext) using AppConfig class
    ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

    // Get the PaymentService bean from the Spring container
    PaymentService service = context.getBean(PaymentService.class);

    // Call the checkout method with amount 30000
    service.checkout(30000);
  }
}
