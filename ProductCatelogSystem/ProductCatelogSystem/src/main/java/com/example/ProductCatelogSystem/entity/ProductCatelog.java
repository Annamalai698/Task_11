package com.example.ProductCatelogSystem.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "productCatelog_db")
public class ProductCatelog {

    @Id
    private int productId;

    private String productName;

    private double productPrice;

    private String productCategory;
}
