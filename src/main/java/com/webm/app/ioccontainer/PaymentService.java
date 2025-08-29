package com.webm.app.ioccontainer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {

  private  final Payment payment;

  @Autowired
  public PaymentService(@Qualifier("debitCard") Payment payment) {
    this.payment = payment;
  }

  public void checkout(int amount) {
    payment.doTransaction(amount);
  }
}
