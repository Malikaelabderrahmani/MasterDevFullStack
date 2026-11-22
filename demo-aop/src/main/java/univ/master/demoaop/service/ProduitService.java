package univ.master.demoaop.service;

import org.springframework.stereotype.Service;

@Service
public class ProduitService {

    public String trouver(long id) {
        System.out.println("    >>> corps de ProduitService.trouver(" + id + ")");
        if (id <= 0) {
            throw new IllegalArgumentException("id invalide : " + id);
        }
        return "Produit " + id;
    }
}
