package com.example.ProductCatelogSystem.controller;


import com.example.ProductCatelogSystem.entity.ProductCatelog;
import com.example.ProductCatelogSystem.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@CrossOrigin(origins = "http://localhost:63342")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/save")
    public ProductCatelog saveProduct(@RequestBody ProductCatelog productCatelog){
        return productService.saveProduct(productCatelog);
    }

    @GetMapping("/getAll")
    public List<ProductCatelog> getAllProduct(){
        return productService.getAllProduct();
    }
}
