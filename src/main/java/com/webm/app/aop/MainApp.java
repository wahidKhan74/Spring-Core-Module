package com.webm.app.aop;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

  public static void main(String[] args) {

    ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

    PaymentService service = ctx.getBean(PaymentService.class);
    service.makePayment(5000.0);
  }
}
