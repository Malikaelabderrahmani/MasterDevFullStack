package univ.master.demoaop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class TransformAspect {

    @Around("execution(* univ.master.demoaop.service.CommandeService.passer(..))")
    public Object plafonner(ProceedingJoinPoint pjp) throws Throwable {
        Object[] args = pjp.getArgs();      // { produitId, quantite }
        int quantite = (int) args[1];

        if (quantite > 10) {
            System.out.println("[TRANSFORM] quantite " + quantite + " ramenee a 10");
            args[1] = 10;                   // on remplace le paramètre
        }
        return pjp.proceed(args);           // on appelle la méthode avec les NOUVEAUX arguments
    }

    @Around("execution(* univ.master.demoaop.service.ProduitService.trouver(..))")
    public Object majuscules(ProceedingJoinPoint pjp) throws Throwable {
////        String resultat = (String) pjp.proceed();      // on lit la valeur retournée
//
//        String modifie = resultat.toUpperCase();
//        System.out.println("[TRANSFORM] retour " + resultat + " devient " + modifie);
        return null;                                // on renvoie la NOUVELLE valeur
    }
}
