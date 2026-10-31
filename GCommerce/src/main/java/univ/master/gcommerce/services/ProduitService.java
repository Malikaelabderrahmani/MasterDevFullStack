package univ.master.gcommerce.services;

import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.stereotype.Service;
import univ.master.gcommerce.dtos.ProduitDTO;
import univ.master.gcommerce.entities.Produit;
import univ.master.gcommerce.repositories.ProduitRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProduitService {

    final ProduitRepository produitRepository;//spring boot qui charge d;ajouter le repo dans le demarage

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }


    public Produit addProduit( Produit produit) {
        return produitRepository.save(produit);
    }

    public List<ProduitDTO> getAllProduits() {
        return produitRepository.findAll().stream().map(Produit::toDTO).toList();
    }

    public Produit getProduitById(UUID id) {
        return produitRepository.findById(id).orElse(null);
    }

    public boolean deleteProduitById(UUID id) {
        produitRepository.deleteById(id);
        return !produitRepository.existsById(id);
    }
}
