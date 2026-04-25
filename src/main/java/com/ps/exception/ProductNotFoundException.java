package com.ps.exception;

public class ProductNotFoundException extends RuntimeException
{
    public ProductNotFoundException(Long id)
    {
        super("Product Not Found Exception with id"+id) ;
    }
}
