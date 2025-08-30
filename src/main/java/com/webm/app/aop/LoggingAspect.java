package com.webm.app.aop;

import org.aspectj.lang.annotation.*;

@Aspect
public class LoggingAspect {

  @Before("execution(* PaymentService.makePayment(..))")
  public void logBefore() {
    System.out.println("[LOG] Before making payment...");
  }

  // 2. After advice (runs always, success or failure)
  @After("execution(* PaymentService.makePayment(..))")
  public void logAfter() {
    System.out.println("[LOG] After making payment (success or fail).");
  }

  // 3. After Returning advice (runs only if success)
  @AfterReturning("execution(* PaymentService.makePayment(..))")
  public void logAfterReturning() {
    System.out.println("[LOG] Payment completed successfully.");
  }

  // 4. After Throwing advice (runs only if exception happens)
  @AfterThrowing("execution(* PaymentService.makePayment(..))")
  public void logAfterThrowing() {
    System.out.println("[LOG] Payment failed due to exception!");
  }
}
