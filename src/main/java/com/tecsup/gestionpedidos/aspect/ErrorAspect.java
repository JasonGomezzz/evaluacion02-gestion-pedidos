package com.tecsup.gestionpedidos.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ErrorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.tecsup.gestionpedidos.service.*.*(..))",
            throwing = "ex"
    )
    public void capturarError(JoinPoint joinPoint, Exception ex) {
        System.out.println("!!! ERROR en: " + joinPoint.getSignature().getName());
        System.out.println("!!! Mensaje: " + ex.getMessage());
    }
}