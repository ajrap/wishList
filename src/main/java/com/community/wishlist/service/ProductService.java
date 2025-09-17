package com.community.wishlist.service;

import com.community.wishlist.exception.ResourceNotFoundException;
import com.community.wishlist.model.Product;
import com.community.wishlist.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product create(Product product) {
        return this.productRepository.save(product);
    }

    public Optional<Product> findById(UUID id) {
        return this.productRepository.findById(id);

    }

    public List<Product> getAll(){
        return new ArrayList<>(this.productRepository.findAll());
    }


    public Product update(Product newProduct, UUID id) throws ResourceNotFoundException{
        Optional<Product> optionalProduct = this.findById(id);
        Product product = optionalProduct.orElseThrow(()-> new ResourceNotFoundException(""));
        product.setTitle(newProduct.getTitle());
        product.setPrice(newProduct.getPrice());
        return product;

    }

    @Transactional
    public void delete(UUID id) throws ResourceNotFoundException{
        Optional<Product> optionalProduct = this.findById(id);
        Product product = optionalProduct.orElseThrow(()-> new ResourceNotFoundException(""));
        this.productRepository.delete(product);
    }


}
