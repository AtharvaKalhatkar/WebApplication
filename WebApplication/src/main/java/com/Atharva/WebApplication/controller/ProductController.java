package com.Atharva.WebApplication.controller;

import com.Atharva.WebApplication.model.Product;
import com.Atharva.WebApplication.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping ("/product")
    public List<Product> getProduct(){
        return service.getproduct();

    }

    @GetMapping ("/product/{prodid}")
    public Product getProductById( @PathVariable int prodid){
        return service.getProductById(prodid);


    }
    @PostMapping("/product")
    public void addproduct(@RequestBody Product product){
        System.out.println(product);
        service.addproduct(product);

    }
    @PutMapping("/product")
    public void updateproduct(@RequestBody Product prod){
        service.updateproduct(prod);
        System.out.println(prod);

    }

    @DeleteMapping("/product/{prodId}")
    public void deleteproduct(@PathVariable int prodId){
        service.deleteproduct(prodId);
        System.out.println("Removed item:"+prodId);


    }
}
