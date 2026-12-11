package com.krmall50.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    @Pointcut("execution(* com.krmall50.service..*(..))")
    public void allFunctions(){};

    @Before("allFunctions()")
    public void logBefore(JoinPoint jp){
        System.out.println("Executing: " + jp.getSignature());
    }
    @Around("allFunctions()")
    public Object handleNull(ProceedingJoinPoint pjp) throws Throwable{
        Object value = pjp.proceed();
        if(value == null){
            System.out.println("Method: " + pjp.getSignature() + ": Invalid value");
        }
        return value;
    }
}
