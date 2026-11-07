package univ.master.gcommerce.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import univ.master.gcommerce.dtos.ProduitDTO;
import univ.master.gcommerce.entities.CategorieStats;
import univ.master.gcommerce.entities.Produit;
import univ.master.gcommerce.repositories.ProduitRepository;
import univ.master.gcommerce.services.ProduitService;
import univ.master.gcommerce.specifications.ProduitSpecifications;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("ventes")
public class ProduitController {

    final ProduitService produitService;
    private final ProduitRepository produitRepository;

    public ProduitController(ProduitService produitService, ProduitRepository produitRepository) {
        this.produitService = produitService;
        this.produitRepository = produitRepository;
    }


//    final private ProduitRepository produitRepository;
//    public ProduitController(ProduitRepository produitRepository)
//    {
//        this.produitRepository = produitRepository;
//    }
//    @GetMapping("bonjour")
//    public String bonjour()
//    {
//        return "bonjour";
//    }
//
//    @GetMapping("bonjour/{nom}")
//    public String bonjourNomPV(@PathVariable String nom)
//    {
//        return "Bonjour " + nom;
//    }
//
//    @GetMapping("bonjour2")
//    public String bonjourNomRP(@RequestParam String nom)
//    {
//        return "Bonjour " + nom;
//    }
//
//    @GetMapping("hello")
//    public String hello(@RequestHeader(name="user-agent") String header)
//    {
//        return "header "+header;
//    }
//
//    @PostMapping("produits")
//    public String addProduit(@RequestBody Produit produit)
//    {
//        produitRepository.save(produit);
//        return produit.toString();
//    }

    @PostMapping("produits")
    public Produit addProduit(@Parameter(description = "Introduire un nouveau produit") @RequestBody Produit produit)
    {
        return produitService.addProduit(produit);
    }

    @Operation(description = "Renvoyer tout les produits")
    @GetMapping("produits")
    //pagination : si on a 1000 produits donc on va pas afficher tout cela dans une seule page
    //?page=3&size=10 page affiche la page que vous voulez et size affiche le nb de produits que vous voulez
    //@RequestParam prend chaine de caracteres puis la transformer en int implicitement c'est pour cela "0"
    public List<ProduitDTO> getAllProduits(@RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "2") int size)
    {
        return produitService.getAllProduits(page, size).stream().map(Produit::toDTO).toList();
    }

    @GetMapping("produits/{id}")
    public ProduitDTO getProduitById(@PathVariable UUID id)
    {
        return produitService.getProduitById(id).toDTO();
    }

    @DeleteMapping("produits/{id}")
    public boolean deleteProduit(@PathVariable UUID id)
    {
        return produitService.deleteProduitById(id);
    }

    @GetMapping("produits/stats")
    public List<CategorieStats> stats()
    {
        return produitService.compterProduitsParCategorie();
    }

    @GetMapping("produits/search")
    public List<ProduitDTO> rechercher(
            @RequestParam(required = false) String designation,
            @RequestParam(required = false) Double prixMax,
                    @RequestParam(required = false) String categorieNom
    )
    {
        Specification<Produit> spec = Specification.unrestricted();
        if (designation!=null && !designation.isBlank())
        {
            spec=spec.and(ProduitSpecifications.designationContient(designation));
        }
        if (prixMax != null)
        {
            spec = spec.and(ProduitSpecifications.prixInferieur(prixMax));
        }
        if (categorieNom != null && !categorieNom.isBlank())
        {
            spec = spec.and(ProduitSpecifications.dansCategorie(categorieNom));
        }
        return produitRepository.findAll(spec).stream().map(Produit::toDTO).toList();
    }

}
