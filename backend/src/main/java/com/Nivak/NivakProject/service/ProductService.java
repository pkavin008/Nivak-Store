package com.Nivak.NivakProject.service;

import com.Nivak.NivakProject.model.Product;
import com.Nivak.NivakProject.repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private Repo repo;

    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product addProducts(Product product) {
        return repo.save(product);
    }

    public Product updateProduct(int id, Product productDetails) {
        Optional<Product> optionalProduct = repo.findById(id);
        if(optionalProduct.isPresent()) {
            Product product = optionalProduct.get();
            product.setName(productDetails.getName());
            product.setDescription(productDetails.getDescription());
            product.setPrice(productDetails.getPrice());
            product.setCategory(productDetails.getCategory());
            product.setImageUrl(productDetails.getImageUrl());
            return repo.save(product);
        }
        return null;
    }

    public Product getProductById(int id) {
        return repo.findById(id).orElse(null);
    }

    public boolean deleteProduct(int id) {
        if(repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}