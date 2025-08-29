package com.webm.app.tightcoupling;

public class DebitCard {
  public void doTransaction(int amount) {
    System.out.println("Paid using Debit Card: " + amount);
  }
}
