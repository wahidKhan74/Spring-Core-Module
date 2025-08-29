package com.webm.app.loosecoupling;

public class Main {
  public static void main(String[] args) {

    // Dependency inject via constructor
    Shopping shopDebit = new Shopping( new DebitCard());
    shopDebit.checkout(5000);

    Shopping shopCredit = new Shopping( new CreditCard());
    shopCredit.checkout(5000);

    System.out.println("--------------------");

    // Dependency inject via setter
    Shopping shopDebit2 = new Shopping();
    shopDebit2.setPayment(new DebitCard());
    shopDebit2.checkout(15000);

    Shopping shopCredit2 = new Shopping();
    shopCredit2.setPayment(new CreditCard());
    shopCredit2.checkout(6000);

  }
}
