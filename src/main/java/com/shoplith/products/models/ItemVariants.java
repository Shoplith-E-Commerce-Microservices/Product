package com.shoplith.products.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.shoplith.products.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemVariants {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String slug;

    private Status status;

    private double weight;
    
    private double price;

    @ManyToOne
    @JsonBackReference
    private Items item;

    @Column(name = "listed_price")
    private double listedPrice;

    @Column(name = "cost_price")
    private double costPrice;





    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;



}
