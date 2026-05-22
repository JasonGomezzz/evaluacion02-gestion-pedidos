package com.tecsup.gestionpedidos.aspect;

import com.tecsup.gestionpedidos.model.AuditoriaLog;
import com.tecsup.gestionpedidos.repository.AuditoriaLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.sql.Timestamp;
import java.time.Instant;

@Aspect
@Component
public class AuditoriaAspect {

    @Autowired
    private AuditoriaLogRepository auditoriaLogRepository;

    @After("execution(* com.tecsup.gestionpedidos.service.*.*(..))")
    public void registrarAuditoria(JoinPoint joinPoint) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String usuario = (auth != null) ? auth.getName() : "anonimo";

            AuditoriaLog log = new AuditoriaLog();
            log.setAccion(joinPoint.getSignature().getDeclaringTypeName());
            log.setMetodo(joinPoint.getSignature().getName());
            log.setFecha(Timestamp.from(Instant.now()));
            log.setUsuario(usuario);

            auditoriaLogRepository.save(log);
        } catch (Exception e) {
            System.out.println("Error al registrar auditoría: " + e.getMessage());
        }
    }
}