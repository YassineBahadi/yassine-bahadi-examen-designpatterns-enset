package com.yassine.yassinebahadiexamendesignpatternsenset.aspect;

import com.yassine.yassinebahadiexamendesignpatternsenset.security.Role;
import com.yassine.yassinebahadiexamendesignpatternsenset.security.UtilisateurCourant;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @author pc
 **/
//@Aspect
//@Component
//@Order(2)
//public class SecuriteAspect {
//
//    @Around("execution(* com.yassine.yassinebahadiexamendesignpatternsenset.model.Expedition.expedier(..)) || " +
//            "execution(* com.yassine.yassinebahadiexamendesignpatternsenset.model.Expedition.confirmerLivraison(..))")
//    public Object verifierAcces(ProceedingJoinPoint joinPoint)
//            throws Throwable {
//
//        if (UtilisateurCourant.getRole() != Role.AGENT) {
//            throw new SecurityException(
//                    "Accès refusé : rôle AGENT requis");
//        }
//
//        return joinPoint.proceed();
//    }
//}