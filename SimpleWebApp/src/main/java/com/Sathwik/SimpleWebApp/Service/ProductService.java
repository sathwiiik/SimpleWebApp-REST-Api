package com.Sathwik.SimpleWebApp.Service;

import com.Sathwik.SimpleWebApp.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>( Arrays.asList(new Product(101, "Canon", 40000),
            new Product(102, "Lenovo", 75000),
            new Product(103, "Iphone", 55000),
            new Product(104, "Ear buds", 1200)));

    public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(int prodId) {
        return products.stream()
                .filter(p -> p.getProdId() == prodId)
                .findFirst().get();

    }

    public void addProduct(Product prod) {

        products.add(prod);
    }

    public void updateProduct(Product prod) {
        int index = 0;
        for(int i = 0; i < products.size(); i++) {
            if(products.get(i).getProdId() == prod.getProdId()) {
                products.set(index, prod);
            }
        }
    }

    public void deleteProduct(int prodId) {
        int index = 0;
        for(int i = 0; i < products.size(); i++) {
            if(products.get(i).getProdId() == prodId) {
                index = i;

                products.remove(index);
            }
        }
    }
}
