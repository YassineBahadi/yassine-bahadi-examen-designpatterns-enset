package com.yassine.yassinebahadiexamendesignpatternsenset.security;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * @author pc
 **/
@Aspect
@Component
public class SecuriteAspect {

    @Around("execution(* com.yassine.yassinebahadiexamendesignpatternsenset.model.Expedition.expedier(..)) || " +
            "execution(* com.yassine.yassinebahadiexamendesignpatternsenset.model.Expedition.confirmerLivraison(..))")
    public Object verifierAcces(ProceedingJoinPoint joinPoint)
            throws Throwable {

        if (UtilisateurCourant.getRole() != Role.AGENT) {
            throw new SecurityException(
                    "Accès refusé : rôle AGENT requis");
        }

        return joinPoint.proceed();
    }
}
