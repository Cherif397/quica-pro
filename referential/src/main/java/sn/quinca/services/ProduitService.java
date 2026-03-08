package sn.quinca.services;

import sn.quinca.dto.ProduitResponse;
import sn.quinca.dto.request.ProduitRequest;

import java.util.List;

public interface ProduitService {
    List<ProduitResponse> retrieveAllProduits();
    ProduitResponse register(ProduitRequest produitRequest);
}
