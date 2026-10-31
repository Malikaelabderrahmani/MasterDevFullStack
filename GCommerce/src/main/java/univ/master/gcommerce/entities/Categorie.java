package univ.master.gcommerce.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import univ.master.gcommerce.dtos.CategorieDTO;
import univ.master.gcommerce.dtos.ProduitDTO;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;

    @OneToMany(mappedBy = "categorie")//@OneToMany(fetch = FetchType.LAZY)//la categorie avec une liste de produits vide, mais cete regle et appele or web avec controlleur il apple aussi les produits
    //@OneToMany(fetch = FetchType.EAGER)//la categorie avec la liste de produits
    List<Produit> produits;//on a un get et un set avec categorie.getProduits ici on recupere tout les produits
    public CategorieDTO toDTO()
    {
        return new CategorieDTO(id, nom);
    }
}
