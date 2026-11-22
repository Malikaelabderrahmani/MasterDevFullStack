package univ.master.demoaop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ControllerAspect {

    @Pointcut("execution(* univ.master.demoaop.controller..*.*(..))")
    public void controllers() {
    }

    @Before("controllers()")
    public void avant(JoinPoint jp) {
        System.out.println("[WEB-AVANT] " + nom(jp));
    }

    @After("controllers()")
    public void apres(JoinPoint jp) {
        System.out.println("[WEB-APRES] " + nom(jp));
    }

    private String nom(JoinPoint jp) {
        return jp.getSignature().getDeclaringType().getSimpleName() + "." + jp.getSignature().getName();
    }
}
