package univ.master.gcommerce.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import univ.master.gcommerce.dtos.ProduitDTO;
import univ.master.gcommerce.entities.CategorieStats;
import univ.master.gcommerce.entities.Produit;

import java.util.List;
import java.util.UUID;
//automatiquement il connait il s'agit d'une repository sans @repository
//Faire GroupBy
public interface ProduitRepository extends JpaRepository<Produit, UUID>,
                                            JpaSpecificationExecutor<Produit> {
    @Query("select new univ.master.gcommerce.entities.CategorieStats(p.categorie.nom, count(p), avg(p.prix)) from Produit p group by p.categorie.nom")//GPQL travaillet avec les entitees
    List<CategorieStats> compterProduitsParCategorie();

    List<Produit> findByCategorieNom(String nomcat);
    //ici il va renvoyer juste une liste de liste si pour cela on doit creer une strcuture de donner pour recuperer les donnees
    //si on a plusieurs filtre on doit avoir findByVille, findByCategorie, findByFournisseur, findByVilleAndFournisseur.......bcp de fonctions
    //les specifications dasn springboot sont des requetes dynamique




}