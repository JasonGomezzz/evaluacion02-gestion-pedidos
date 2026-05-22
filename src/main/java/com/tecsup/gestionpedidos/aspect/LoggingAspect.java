package com.tecsup.gestionpedidos.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.tecsup.gestionpedidos.service.*.*(..))")
    public void logAntes(JoinPoint joinPoint) {
        System.out.println(">>> INICIO: " + joinPoint.getSignature().getName());
    }

    @After("execution(* com.tecsup.gestionpedidos.service.*.*(..))")
    public void logDespues(JoinPoint joinPoint) {
        System.out.println("<<< FIN: " + joinPoint.getSignature().getName());
    }
}