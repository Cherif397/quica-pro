package sn.quinca.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.UUID;

public class Produit {
    private UUID id;
    private String label;
    private String description;
}