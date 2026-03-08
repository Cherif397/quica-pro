package sn.quinca.dto;

import lombok.*;

@AllArgsConstructor @NoArgsConstructor
@Getter
@Setter
@Builder
public class ProduitResponse {
    private String id;
    private String code;
    private String libelle;
    private int seuil;
    private String description;
}
