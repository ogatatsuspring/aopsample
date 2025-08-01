package com.example.aopsample.aop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class LoggingAspect {
  
  @Before( "execution( * com.example.aopsample.service.TargetService.*(..) )" )
  public void beforeAdvice( JoinPoint joinPoint ) {
    System.out.println( "**** @Before ****" );
    LocalDateTime startTime = LocalDateTime.now();
    String formattedTime = startTime.format( DateTimeFormatter.ofPattern( "HH:mm:ss:SSS" ) );
    System.out.println( "--------【@Before】--------" );
    System.out.println( "Before method: " + joinPoint.getSignature() );
    System.out.println( "メソッド開始: " + formattedTime );
  }
  
  @After( "execution( * com.example.aopsample.service.TargetService.*(..) )" )
  public void afterAdvice( JoinPoint joinPoint ) {
    System.out.println( "**** @After ****" );
    LocalDateTime endTime = LocalDateTime.now();
    String formattedTime = endTime.format( DateTimeFormatter.ofPattern( "HH:mm:ss:SSS" ) );
    System.out.println( "--------【@After】--------" );
    System.out.println( "After method: " + joinPoint.getSignature() );
    System.out.println( "メソッド終了: " + formattedTime );
  }
  
  @Around( "execution( * com.example.aopsample.service.TargetService.*(..) )" )
  public Object aroundAdvice( ProceedingJoinPoint joinPoint ) throws Throwable {
    System.out.println( "**** @Around START ****" );
    long startTime = System.currentTimeMillis();
    System.out.println( "====【@Around: 前】====" );
    System.out.println( "■Target" );
    System.out.println( "　クラス: " + joinPoint.getSignature().getDeclaringTypeName() );
    System.out.println( "　メソッド: " + joinPoint.getSignature().getName() );
    System.out.println( "　Signature(): " + joinPoint.getSignature() );
    
    Object result = joinPoint.proceed();
    //Object result = null;
    
    System.out.println( "====【@Around: 後】====" );
    long elapsedTime = System.currentTimeMillis() - startTime;
    System.out.println( "Method execution time: " + elapsedTime + "milliseconds." );
    System.out.println( "**** @Around FINISH ****" );
    
    return result;
    
  }
  
}
