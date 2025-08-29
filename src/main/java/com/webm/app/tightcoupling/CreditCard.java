package com.webm.app.tightcoupling;

public class CreditCard {
  public void doTransaction(int amount) {
    System.out.println("Paid using Credit Card: " + amount);
  }
}
