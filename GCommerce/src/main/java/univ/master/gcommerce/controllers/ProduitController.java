package univ.master.gcommerce.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.bind.annotation.*;
import univ.master.gcommerce.dtos.ProduitDTO;
import univ.master.gcommerce.entities.Produit;
import univ.master.gcommerce.repositories.ProduitRepository;
import univ.master.gcommerce.services.ProduitService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("ventes")
public class ProduitController {

    final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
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
    public List<ProduitDTO> getAllProduits()
    {
        return produitService.getAllProduits();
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

}
