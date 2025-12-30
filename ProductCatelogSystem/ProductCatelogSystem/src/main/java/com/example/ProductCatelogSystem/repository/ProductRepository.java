package com.example.ProductCatelogSystem.repository;

import com.example.ProductCatelogSystem.entity.ProductCatelog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends MongoRepository<ProductCatelog,Integer> {
}
