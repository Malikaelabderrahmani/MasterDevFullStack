package univ.master.gcommerce.services;

import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.stereotype.Service;
import univ.master.gcommerce.entities.Produit;
import univ.master.gcommerce.repositories.ProduitRepository;

import java.util.List;

@Service
public class ProduitService {

    final ProduitRepository produitRepository;//spring boot qui charge d;ajouter le repo dans le demarage

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }


    public Produit addProduit( Produit produit) {
        return produitRepository.save(produit);
    }

    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }
}
