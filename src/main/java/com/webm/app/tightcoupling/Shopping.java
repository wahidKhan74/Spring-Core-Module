package com.webm.app.tightcoupling;

public class Shopping {

  // Here Shopping is directly depended on CreditCard
  private CreditCard creditCard  = new CreditCard(); // tightly coupled classes

  public void checkout(int amount) {
    creditCard.doTransaction(amount);
  }
}
