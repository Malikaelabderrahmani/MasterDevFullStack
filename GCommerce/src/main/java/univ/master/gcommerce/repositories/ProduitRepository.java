package univ.master.gcommerce.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import univ.master.gcommerce.entities.Produit;

import java.util.UUID;
//automatiquement il connait il s'agit d'une repository sans @repository
public interface ProduitRepository extends JpaRepository<Produit, UUID> {



}