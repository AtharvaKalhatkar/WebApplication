package com.Atharva.WebApplication.service;

import com.Atharva.WebApplication.model.Product;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101, "Iphone 16", 130000),
            new Product(102, "Samsung", 120000),
            new Product(103, "MacOS", 50000)));


    public List<Product> getproduct() {
        return products;

    }

    public Product getProductById(int prodid) {
        return products.stream()
                .filter(p -> p.getProdid() == prodid)
                .findFirst().get();

    }

    public void addproduct(Product product) {
        products.add(product);


    }

    public void updateproduct(Product prod) {

        int index = 0;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProdid() == prod.getProdid()) ;
            index = i;
            products.set(index, prod);


        }
    }

    public void deleteproduct(int prodId) {
        int index = 0;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProdid() == prodId) ;
            index = i;
            products.remove(index);

        }
    }
}


