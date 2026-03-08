package sn.quinca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.quinca.entities.Produit;

import java.util.UUID;

public interface ProduitRepository extends JpaRepository<Produit, UUID> {
}
