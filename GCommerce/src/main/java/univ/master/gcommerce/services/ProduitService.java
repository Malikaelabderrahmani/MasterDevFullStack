package univ.master.gcommerce.services;

import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import univ.master.gcommerce.dtos.ProduitDTO;
import univ.master.gcommerce.entities.CategorieStats;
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

    public Page<Produit> getAllProduits(int page, int size) {
        PageRequest pagination = PageRequest.of(page, size, Sort.by("designation").ascending());
        return produitRepository.findAll(pagination);
    }

    public Produit getProduitById(UUID id) {
        return produitRepository.findById(id).orElse(null);
    }

    public boolean deleteProduitById(UUID id) {
        produitRepository.deleteById(id);
        return !produitRepository.existsById(id);
    }

    public List<CategorieStats> compterProduitsParCategorie() {
        return produitRepository.compterProduitsParCategorie();
    }
}
