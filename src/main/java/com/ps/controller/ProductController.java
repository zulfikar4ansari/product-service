package com.ps.controller;

import com.ps.entity.Product;
import com.ps.service.ProductService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(name="Product APIs", description = "Its related to products")
public class ProductController
{
    private final ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService=productService;
    }

    @PostMapping
    @Operation(summary = "create product",description = "creats new product")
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
    @Operation(summary = "Get Product By ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product Found"),
            @ApiResponse(responseCode = "404", description = "Product Not Found"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    public Product getById(@Parameter(description = "Parameter id is passes", example = "101") @PathVariable Long id)
    {
        return productService.getById(id);
    }


    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody Product product)
    {
        return productService.update(id,product);
    }

    @DeleteMapping
    @Hidden
    public String delete(@PathVariable Long id)
    {
        productService.delete(id);
        return "Product with id" +id+"has been deleted";
    }


}
