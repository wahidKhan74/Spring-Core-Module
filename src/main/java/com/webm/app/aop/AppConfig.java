package com.webm.app.aop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class AppConfig {

  @Bean
  public Payment creditCardPayment() {
    return new CreditCardPayment();
  }

  @Bean
  public PaymentService paymentService() {
    return new PaymentService(creditCardPayment());
  }

  @Bean
  public LoggingAspect loggingAspect() {
    return new LoggingAspect();
  }

  @Bean
  public TransactionAspect transactionAspect() {
    return new TransactionAspect();
  }
}
