package com.krmall50.aspect;

import io.micrometer.observation.annotation.ObservationKeyValue;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {
    @Pointcut("execution (* com.krmall50.service.*.*(..))")
    public void allFunctions(){};

    @Around("allFunctions()")
    public Object logPerformance(ProceedingJoinPoint pjp) throws Throwable{
        long start = System.nanoTime();
        try{
            Object result = pjp.proceed();
            long time = (System.nanoTime() - start) / 1000000;
            System.out.println("Method " + pjp.getSignature() + " executed in " + time + "ms.");
            return result;
        } catch (Throwable throwable){
            long time = (System.nanoTime() - start) / 1000000;
            System.out.println("Method " + pjp.getSignature() + " failed in " + time + "ms.");
            throw throwable;
        }
    }
}