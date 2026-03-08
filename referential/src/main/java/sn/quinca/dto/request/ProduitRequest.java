package sn.quinca.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@AllArgsConstructor @NoArgsConstructor
@Data @Builder
public class ProduitRequest {
    private String code;
    private String libelle;
    private int seuil;
    private String description;
}
