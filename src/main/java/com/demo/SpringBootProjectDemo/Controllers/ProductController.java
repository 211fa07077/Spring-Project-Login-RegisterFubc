package com.demo.SpringBootProjectDemo.Controllers;
import com.demo.SpringBootProjectDemo.Services.ProductServices;
import model.ecommerce.category.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
@RestController
public class ProductController {

    @Autowired
    ProductServices productServices;

    @GetMapping("/products")
    public List<Product> getProducts() {
        return productServices.getProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) {
        System.out.println(productServices.getProductById(id));
        return productServices.getProductById(id);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product product) {
        productServices.addProduct(product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable int id) {
       productServices.removeProduct(id);
    }
}
