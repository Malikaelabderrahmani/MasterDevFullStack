package univ.master.demoaop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ServiceAspect {

    @Pointcut("execution(* univ.master.demoaop.service..*.*(..))")
    public void services() {
    }

    @Before("services()")
    public void before(JoinPoint jp) {
        System.out.println("[BEFORE] " + nom(jp));
    }

    @After("services()")
    public void after(JoinPoint jp) {
        System.out.println("[AFTER] " + nom(jp));
    }

    @AfterReturning(pointcut = "services()", returning = "resultat")
    public void afterReturning(JoinPoint jp, Object resultat) {
        System.out.println("[AFTER-RETURNING] " + nom(jp) + " a retourne : " + resultat);
    }

    @AfterThrowing(pointcut = "services()", throwing = "ex")
    public void afterThrowing(JoinPoint jp, Exception ex) {
        System.out.println("[AFTER-THROWING] " + nom(jp) + " a leve : " + ex.getMessage());
    }

    @Around("services()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("[AROUND-DEBUT] " + nom(pjp));

        Object resultat = pjp.proceed();   // exécute la suite : @Before, la méthode, les @After...

        System.out.println("[AROUND-FIN] " + nom(pjp));
        return resultat;
    }

    private String nom(JoinPoint jp) {
        return jp.getSignature().getDeclaringType().getSimpleName() + "." + jp.getSignature().getName();
    }
}
