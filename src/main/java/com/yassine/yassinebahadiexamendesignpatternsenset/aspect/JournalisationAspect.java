package com.yassine.yassinebahadiexamendesignpatternsenset.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * @author pc
 **/
@Aspect
@Component
public class JournalisationAspect {

    @Around("execution(* com.yassine.yassinebahadiexamendesignpatternsenset.model..*(..))")
    public Object journaliser(ProceedingJoinPoint joinPoint)
            throws Throwable {

        String methode = joinPoint.getSignature().getName();

        try {
            Object resultat = joinPoint.proceed();

            System.out.println("[AOP] " + methode + " : SUCCÈS");

            return resultat;

        } catch (Throwable e) {

            System.out.println("[AOP] " + methode + " : EXCEPTION - "
                    + e.getMessage());

            throw e;
        }
    }
}
