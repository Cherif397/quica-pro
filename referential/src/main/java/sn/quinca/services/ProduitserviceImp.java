package sn.quinca.services;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import sn.quinca.dto.ProduitResponse;
import sn.quinca.dto.request.ProduitRequest;
import sn.quinca.entities.Produit;
import sn.quinca.mappers.ProduitMapper;
import sn.quinca.repositories.ProduitRepository;

import java.util.List;

@Service
@Transactional
public class ProduitserviceImp implements ProduitService {
    private ProduitRepository repository;
    private ProduitMapper produitMapper;
    public ProduitserviceImp(ProduitRepository repository, ProduitMapper produitMapper) {
        this.repository = repository;
        this.produitMapper = produitMapper;
    }

    public List<ProduitResponse> retrieveAllProduits() {
        return repository.findAll().stream().map(
            produitMapper::toResponse
        ).toList();
    }

    public ProduitResponse register(ProduitRequest produitRequest) {

        if (produitRequest == null) {
            throw new IllegalArgumentException("Produit request cannot be null");
        }

        Produit produit = produitMapper.toEntity(produitRequest);
        Produit savedProduit = repository.save(produit);

        return produitMapper.toResponse(savedProduit);
    }
}
