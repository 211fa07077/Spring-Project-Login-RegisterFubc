package com.demo.SpringBootProjectDemo.Services;

import model.ecommerce.category.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductServices {

    List<Product> products = new ArrayList<>( Arrays.asList(new Product(101,"Iphone",10000),
                                            new Product(102,"Samsung",20000),
                                            new Product(103,"OnePlus",30000),
                                            new Product(104,"Oppo",40000),
                                            new Product(105,"Vivo",50000)));
    public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(int id){
        for(int i=0;i<products.size();i++) {
            if(id==products.get(i).getId()) {
                return products.get(i);
            }
        }
        System.out.println("Not found"+id);
        return null;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(int id) {
        products.removeIf(product -> product.getId() == id);
    }
}
