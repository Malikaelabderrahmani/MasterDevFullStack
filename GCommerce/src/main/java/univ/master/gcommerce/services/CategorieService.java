package univ.master.gcommerce.services;

import org.springframework.stereotype.Service;
import univ.master.gcommerce.dtos.CategorieDTO;
import univ.master.gcommerce.dtos.ProduitDTO;
import univ.master.gcommerce.entities.Categorie;
import univ.master.gcommerce.entities.Produit;
import univ.master.gcommerce.repositories.CategorieRepository;
import univ.master.gcommerce.repositories.ProduitRepository;

import java.util.List;

@Service
public class CategorieService {

    final CategorieRepository categorieRepository;
    final ProduitRepository produitRepository;

    public CategorieService(CategorieRepository categorieRepository, ProduitRepository produitRepository) {
        this.categorieRepository = categorieRepository;
        this.produitRepository = produitRepository;
    }

    public List<CategorieDTO> getAllCategories() {
        return categorieRepository.findAll().stream().map(Categorie::toDTO).toList();
    }

    public Categorie addCategorie(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    public Produit addProduit(String nomcat, Produit produit) {
        Categorie categorie = categorieRepository.findCategorieByNom(nomcat);
//        categorie.getProduits().add(produit);
//        categorieRepository.save(categorie);
        produit.setCategorie(categorie);
        return produitRepository.save(produit);
    }

    public List<ProduitDTO> getAllProduits(String nomcat) {
//        Categorie categorie = categorieRepository.findCategorieByNom(nomcat);
//        //stream en un flux pour appliquer une transfomation quelconque
//        //map applique une transfomation a chaque elemeent de stream
//        return categorie.getProduits().stream().map(Produit::toDTO).toList();
          return produitRepository.findByCategorieNom(nomcat).stream().map(Produit::toDTO).toList();
          //avec n miniscule Categorienom il va penser que tout cela un attribut de produit
    }



    public boolean deleteCategorieById(Long id) {
        categorieRepository.deleteById(id);
        return !categorieRepository.existsById(id);
    }
}
