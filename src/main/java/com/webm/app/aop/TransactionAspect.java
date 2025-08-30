package com.webm.app.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class TransactionAspect {

  @Around("execution(* PaymentService.makePayment(..))")
  public Object manageTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
    Object result = null;

    try {
      System.out.println("[TX] Transaction started");

      // proceed with method execution
      result = joinPoint.proceed();

      System.out.println("[TX] Transaction committed");
    } catch (Exception e) {
      System.out.println("[TX] Transaction rolled back due to: " + e.getMessage());
      throw e; // rethrow for higher-level handling
    } finally {
      System.out.println("[TX] Transaction closed");
    }

    return result;
  }
}
