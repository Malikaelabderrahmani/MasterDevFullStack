package univ.master.gcommerce.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import univ.master.gcommerce.dtos.ProduitDTO;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id; //on utilise pas int car il n'appris pas le null c'eest pour cela on utilisse le Long
    //on doit jamais voir l'id en haut, uuid, ou on doit pas pris l'id pour la selection
    private String designation;
    private double prix;
    private int quantite; //mm on fait public ca va pas marcher
    //class bean : les membres non public, les getters et les setters, consrtucteur pas defaut
    //jackson : la biblio qui fait la transormation entre json et objet java

    @ManyToOne()
    Categorie categorie;

    public ProduitDTO toDTO()
    {
        return new ProduitDTO(id, designation, prix, quantite, categorie.toDTO());
    }

//    public String getNom() {
//        return nom;
//    }
//
//    public double getPrix() {
//        return prix;
//    }
//
//    public void setPrix(double prix) {
//        this.prix = prix;
//    }
//
//    public void setNom(String nom) {
//        this.nom = nom;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    @Override
//    public String toString() {
//        return "Produit{" +
//                "id=" + id +
//                ", nom='" + nom + '\'' +
//                ", prix=" + prix +
//                '}';
//    }
}
