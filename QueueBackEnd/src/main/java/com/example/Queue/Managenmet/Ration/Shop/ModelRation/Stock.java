package com.example.Queue.Managenmet.Ration.Shop.ModelRation;

import jakarta.persistence.Entity;
import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Data
@Entity
public class Stock {
    @Id
    private String itemName;
    private int quantityAvailable;
}
