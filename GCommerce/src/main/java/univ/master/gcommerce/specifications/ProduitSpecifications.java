package univ.master.gcommerce.specifications;

import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;
import univ.master.gcommerce.entities.Produit;

public class ProduitSpecifications {
    public static Specification<Produit> designationContient(String nom)
    {
        //root qui permet d'acceder au attributs de produit, query : la requete jpa select ...., cb: construit la requete sql where ....
        return ((root, query, cb) ->
                cb.like(root.get("designation"), "%"+nom+"%"));
    }

    public static Specification<Produit> prixInferieur(Double prix)
    {
        //root qui permet d'acceder au attributs de produit, query : la requete jpa select ...., cb: construit la requete sql where ....
        //le prix de root soit inferieur a prix passer en parametres
        return ((root, query, cb) ->
                cb.lessThanOrEqualTo(root.get("prix"), prix));
    }

    public static Specification<Produit> dansCategorie(String nom)
    {
        return ((root, query, cb) ->
                cb.equal(root.get("categorie").get("nom"), nom));
    }


}
