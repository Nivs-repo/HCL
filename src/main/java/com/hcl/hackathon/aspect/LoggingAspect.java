package com.hcl.hackathon.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    // Pointcut for all methods in controller, service, repository packages
    @Pointcut("execution(* com.hcl.hackathon..controller..*(..)) || " +
              "execution(* com.hcl.hackathon..service..*(..)) || " +
              "execution(* com.hcl.hackathon..repository..*(..))")
    public void appLayerMethods() {}

    // entry logging
    @Before("appLayerMethods()")
    public void logMethodEntry(JoinPoint joinPoint) {
        MethodSignature method = (MethodSignature) joinPoint.getSignature();
        String layer = getLayerName(method.getDeclaringTypeName());
        log.info("➡ [{}] Entering {}.{} args={}",
                layer,
                method.getDeclaringTypeName(),
                method.getName(),
                joinPoint.getArgs());
    }

    //exit logging
    @AfterReturning(value = "appLayerMethods()", returning = "response")
    public void logMethodExit(JoinPoint joinPoint, Object response) {
        MethodSignature method = (MethodSignature) joinPoint.getSignature();
        String layer = getLayerName(method.getDeclaringTypeName());

        if ("Repository".equals(layer) && response instanceof Collection) {
            log.info("⬅ [{}] Exiting {}.{} returned {} records",
                    layer,
                    method.getDeclaringTypeName(),
                    method.getName(),
                    ((Collection<?>) response).size());
        } else {
            log.info("⬅ [{}] Exiting {}.{} response={}",
                    layer,
                    method.getDeclaringTypeName(),
                    method.getName(),
                    response);
        }
    }

    // exceptions logging
    @AfterThrowing(value = "appLayerMethods()", throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        MethodSignature method = (MethodSignature) joinPoint.getSignature();
        log.error("❌ Exception in {}.{}: {}",
                method.getDeclaringTypeName(),
                method.getName(),
                ex.getMessage(), ex);
    }

    // Helper method to infer layer from package name
    private String getLayerName(String fullClassName) {
        if (fullClassName.contains(".controller.")) {
            return "Controller";
        } else if (fullClassName.contains(".service.")) {
            return "Service";
        } else if (fullClassName.contains(".repository.")) {
            return "Repository";
        }
        return "Unknown";
    }
}
