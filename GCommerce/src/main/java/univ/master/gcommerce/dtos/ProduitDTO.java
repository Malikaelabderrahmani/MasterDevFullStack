package univ.master.gcommerce.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import univ.master.gcommerce.entities.Categorie;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProduitDTO {

    private UUID id;
    private String designation;
    private double prix;
    private int quantite;
    //CategorieDTO categorie; lorsqu'on a plusieurs champs qui sont importants pour produits
    public CategorieDTO categorie;

    //dto est un design pattern pour faire une transformation sur les objets geeralment entre les microservices
    //pour si une entite a plusieurs atttributs on envoie juste ce qui est necessaire
    //resolut le probleme de recursion cyclique

}
