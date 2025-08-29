package com.webm.app.loosecoupling;

public class Shopping {

  // Reference variable  :: loose coupling
  private Payment payment;

  //constructor
  public Shopping(){}

  // Dependency Injection :: 1) DI via contractor , or 2) DI Setter

  // 1) DI via contractor :: loose coupling
  public Shopping(Payment payment){
    this.payment = payment;
  }

  // 2) DI Setter :: loose coupling
  public void setPayment(Payment payment) {
    this.payment = payment;
  }

  public void checkout(int amount) {
    payment.doTransaction(amount);
  }
}
