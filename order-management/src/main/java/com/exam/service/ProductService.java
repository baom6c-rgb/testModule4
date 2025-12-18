package com.exam.service;

import com.exam.model.Category;
import com.exam.model.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll();
    List<Product> findByCategory(Category category);
    Product findById(Long id);
}
