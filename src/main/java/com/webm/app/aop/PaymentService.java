package com.webm.app.aop;

public class PaymentService {

  private Payment payment;

  // Constructor injection
  public PaymentService(Payment payment) {
    this.payment = payment;
  }

  public void makePayment(double amount) {
    payment.pay(amount);
  }
}

