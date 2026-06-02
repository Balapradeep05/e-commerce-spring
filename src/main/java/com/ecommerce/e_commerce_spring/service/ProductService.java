package com.ecommerce.e_commerce_spring.service;

import com.ecommerce.e_commerce_spring.Entity.Product;
import com.ecommerce.e_commerce_spring.repository.ProductRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ProductService {


    @Autowired
    private ProductRespository productRespository;

    public Product saveProduct(Product product){
        return productRespository.save(product);
    }

    public List<Product> saveAllProducts(List<Product> products) {
        return productRespository.saveAll(products);
    }

    public List<Product > findAllProducts(){
        return productRespository.findAll();
    }

    public Optional<Product> getProductById(int id){
        return productRespository.findById(id);
    }

    public Product updateProduct(Product product){
        return productRespository.save(product);
    }

    public void deleteProductById(int product){

        productRespository.deleteById(product);
    }
}
