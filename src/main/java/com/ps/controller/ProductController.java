package com.ps.controller;

import com.ps.entity.Product;
import com.ps.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController
{
    private final ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService=productService;
    }

    @PostMapping
    public Product create(@Valid @RequestBody  Product product)
    {
        return productService.create(product);
    }

    @GetMapping
    public List<Product> getAll()
    {
        return productService.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id)
    {
        return productService.getById(id);
    }


    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody Product product)
    {
        return productService.update(id,product);
    }

    @DeleteMapping
    public String delete(@PathVariable Long id)
    {
        productService.delete(id);
        return "Product with id" +id+"has been deleted";
    }


}
