package com.webm.app.loosecoupling;

public class CreditCard implements  Payment {

  @Override
  public void doTransaction(int amount) {
    System.out.println("Paid using Credit Card: " + amount);
  }
}
