package com.webm.app.ioccontainer;

import org.springframework.stereotype.Component;

@Component
public class CreditCard implements Payment {

  @Override
  public void doTransaction(int amount) {
    System.out.println("Paid using Credit Card: " + amount);
  }
}
