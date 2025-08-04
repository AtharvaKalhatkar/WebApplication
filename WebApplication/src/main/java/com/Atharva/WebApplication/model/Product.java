package com.Atharva.WebApplication.model;

import org.springframework.stereotype.Component;

@Component
public class Product {
    private int Prodid;
    private  String prodname;
    private int price;


    public Product() {

    }

    public Product(int prodid, String prodname, int price) {
        this.prodname = prodname;
        Prodid = prodid;
        this.price = price;
    }

    public int getProdid() {
        return Prodid;
    }

    public void setProdid(int prodid) {
        Prodid = prodid;
    }

    public String getProdname() {
        return prodname;
    }

    public void setProdname(String prodname) {
        this.prodname = prodname;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "Prodid=" + Prodid +
                ", prodname='" + prodname + '\'' +
                ", price=" + price +
                '}';
    }
}
