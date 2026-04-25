package com.ps.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "products")
public class Product
{

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank(message = "Product name should be mandatory")
private String name;

@Positive(message = "Price should be positive number")
private double price;

@Min(value = 0,message = "Quantity Value cannot be less than 0")
private int quantity;

public Product(){

}

public Product(String name, double price, int quantity)
{
    this.name=name;
    this.price=price;
    this.quantity=quantity;
}

public Long getId()
{
    return id;
}
public String getName()
{
    return name;
}

public double getPrice()
{
    return price;
}

public int getQuantity()
{
    return quantity;
}

public void setName(String name)
{
    this.name=name;
}

public void setPrice(double price)
{
    this.price=price;
}

public void setQuantity(int quantity)
{
    this.quantity=quantity;
}



}
