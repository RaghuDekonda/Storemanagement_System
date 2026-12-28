package com.raghuraj.storemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.raghuraj.storemanagement.model.productModel;
import com.raghuraj.storemanagement.service.productService;

@RestController
@RequestMapping("/product")
public class productController {

    @Autowired
    private productService productService;

    @PostMapping("/add")
    public productModel addProduct(@RequestBody productModel product) {
        return productService.addProduct(product);
    }

    @PostMapping("/update/{productId}")
    public productModel updateProduct(@RequestBody productModel product, @PathVariable Long productId) {
        return productService.updateProduct(product, productId);
    }

    @PostMapping("/delete/{productId}")
    public String deleteProduct(@PathVariable Long productId) {
        return productService.deleteProductById(productId);
    }

    @PostMapping("desk/sell")
    public String sellProduct(@RequestBody productModel product) {
        String productName = product.getProductName().toUpperCase();
        float quantity = Float.parseFloat(product.getProductQuantity());
        return productService.sellProduct(productName, quantity);
    }

    @GetMapping("desk/all")
    public List<productModel> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("desk/id/{productId}")
    public productModel getProductById(@PathVariable Long productId) {
        return productService.getProductById(productId);
    }

    @GetMapping("desk/name/{productName}")
    public productModel getProductByName(@PathVariable String productName) {
        productName = productName.toUpperCase();
        return productService.getProductByName(productName);
    }
}
