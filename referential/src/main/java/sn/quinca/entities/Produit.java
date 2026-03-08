package sn.quinca.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

import java.util.UUID;

@Entity
@AllArgsConstructor @NoArgsConstructor @Builder @Getter @Setter
public class Produit {
    @Id @GeneratedValue
    private UUID id;
    @Column(nullable = false, unique = true)
    private String code;
    private String libelle;
    private int seuil;
    private String description;
}
