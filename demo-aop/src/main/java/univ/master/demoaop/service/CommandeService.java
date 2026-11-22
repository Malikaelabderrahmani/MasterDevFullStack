package univ.master.demoaop.service;

import org.springframework.stereotype.Service;

@Service
public class CommandeService {

    private final ProduitService produitService;

    public CommandeService(ProduitService produitService) {
        this.produitService = produitService;
    }

    public String passer(long produitId, int quantite) {
        String produit = produitService.trouver(produitId);
        System.out.println("    >>> corps de CommandeService.passer(" + produitId + ", " + quantite + ")");
        if (quantite <= 0) {
            throw new IllegalArgumentException("quantite invalide : " + quantite);
        }
        return "Commande : " + quantite + " x " + produit;
    }
}
