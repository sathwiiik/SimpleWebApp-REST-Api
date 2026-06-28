package com.Sathwik.SimpleWebApp.Controller;

import com.Sathwik.SimpleWebApp.Model.Product;
import com.Sathwik.SimpleWebApp.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService Service;

    @GetMapping("/Products")
    public List<Product> getProducts(){

        return Service.getProducts();
    }

    @GetMapping("/Products/{prodId}")
    public Product getProductById(@PathVariable int prodId){

        return Service.getProductById(prodId);
    }

    @PostMapping("/Products")
    public void addProduct(@RequestBody Product prod) {

        Service.addProduct(prod);
    }

    @PutMapping("/Products")
    public void updateProduct(@RequestBody Product prod) {
        Service.updateProduct(prod);
    }

    @DeleteMapping("/Products/{prodId}")
    public void deleteProduct(@PathVariable int prodId) {
        Service.deleteProduct(prodId);
    }

}
