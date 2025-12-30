package com.example.ProductCatelogSystem.service;


import com.example.ProductCatelogSystem.entity.ProductCatelog;
import com.example.ProductCatelogSystem.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductCatelog saveProduct(ProductCatelog productCatelog){
        return productRepository.save(productCatelog);
    }

    public List<ProductCatelog> getAllProduct(){
        return productRepository.findAll();
    }
}
