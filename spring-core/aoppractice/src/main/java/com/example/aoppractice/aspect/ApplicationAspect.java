package com.example.aoppractice.aspect;

import com.example.aoppractice.util.LoggerUtil;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ApplicationAspect {

//    @Before("execution(* com.example.aoppractice.service..*(..))")
    @Before("within(com.example.aoppractice.service..*)")
    public void beforeService(JoinPoint jp){
        LoggerUtil.logStart(jp.getSignature().getName());
    }

//    @Around("@within(org.springframework.web.bind.annotation.RestController)")
    @Around("within(com.example.aoppractice.controller..*)")
    public Object aroundController(ProceedingJoinPoint pjp) throws Throwable{
        System.out.println("Before Execution");
        long start= System.currentTimeMillis();
        Object result= pjp.proceed();
        long time= System.currentTimeMillis() - start;
        System.out.println("After Execution");
        System.out.println("Execution Time: "+time);
        return result;
    }

    @AfterReturning(pointcut = "execution(* com.example.aoppractice.controller..*(..))", returning = "result")
    public void afterControllerReturn(JoinPoint jp, Object result ){
        System.out.println("The result of controller is "+ result);
    }

    @AfterThrowing(pointcut = "execution(* com.example.aoppractice.service.order.*(..))", throwing = "ex")
    public void afterServiceException(JoinPoint jp, Exception ex){
        System.out.println("Exception occured " + ex.getMessage());
    }



}
