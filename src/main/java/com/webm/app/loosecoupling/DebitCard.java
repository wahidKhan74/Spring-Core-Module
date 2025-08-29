package com.webm.app.loosecoupling;

public class DebitCard implements  Payment {

  @Override
  public void doTransaction(int amount) {
    System.out.println("Paid using Debit Card: " + amount);
  }
}
