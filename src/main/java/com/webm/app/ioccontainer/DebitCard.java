package com.webm.app.ioccontainer;

import org.springframework.stereotype.Component;

@Component
public class DebitCard implements Payment {

  @Override
  public void doTransaction(int amount) {
    System.out.println("Paid using Debit Card: " + amount);
  }
}
