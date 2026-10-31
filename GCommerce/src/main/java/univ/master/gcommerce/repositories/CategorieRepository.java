package univ.master.gcommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import univ.master.gcommerce.entities.Categorie;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    Categorie findCategorieByNom(String nom);
}
