package sn.quinca.referential;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.quinca.dto.ProduitResponse;
import sn.quinca.services.ProduitserviceImp;

import java.util.List;

@RestController
@RequestMapping("/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitserviceImp produitService;

    @GetMapping
    public ResponseEntity<List<ProduitResponse>> findAll() {
        List<ProduitResponse> produits = produitService.retrieveAllProduits();
        return ResponseEntity.ok(produits);
    }
}
