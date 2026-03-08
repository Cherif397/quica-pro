package sn.quinca.mappers;

import lombok.*;
import org.springframework.stereotype.Component;
import sn.quinca.dto.ProduitResponse;
import sn.quinca.dto.request.ProduitRequest;
import sn.quinca.entities.Produit;

@Component
public class ProduitMapper {
    public ProduitResponse toResponse(Produit produit){
        return ProduitResponse.builder()
                .id(produit.getId().toString())
                .code(produit.getCode())
                .libelle(produit.getLibelle())
                .seuil(produit.getSeuil())
                .description(produit.getDescription())
                .build();
    }

    public Produit toEntity(ProduitRequest produitResponse){
        return Produit.builder()
                .code(produitResponse.getCode())
                .libelle(produitResponse.getLibelle())
                .seuil(produitResponse.getSeuil())
                .description(produitResponse.getDescription())
                .build();
    }
}
