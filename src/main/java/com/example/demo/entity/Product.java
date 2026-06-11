package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="products")

public class Product {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String  name;

    private String description;

    private Double price;

    private Integer stock;

    private String category;

    private String imageUrl;

}
