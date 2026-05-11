package com.ps.service;

import com.ps.entity.Product;
import com.ps.exception.ProductNotFoundException;
import com.ps.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService
{
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository=productRepository;
    }

    public Product create(Product product)
    {
        return productRepository.save(product);
    }

    public List<Product> getAll()
    {
        return productRepository.findAll();
    }

    public Product getById(Long id)
    {
        System.out.println("getById() method executed");


        return productRepository.findById(id).orElseThrow(()->new ProductNotFoundException(id));
    }

    public Product update(Long id, Product product)
    {
        Product existing = getById(id);
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        return productRepository.save(existing);
    }

    public void delete(Long id)
    {
        productRepository.deleteById(id);
    }
}
