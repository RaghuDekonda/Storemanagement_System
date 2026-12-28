package com.raghuraj.storemanagement.service;

import java.util.List;

import com.raghuraj.storemanagement.model.productModel;

public interface productService {

    productModel addProduct(productModel productModel);

    productModel updateProduct(productModel productModel, Long productId);

    String deleteProductById(Long productId);

    String sellProduct(String productName, float quantity);

    List<productModel> getAllProducts();

    productModel getProductById(Long productId);

    productModel getProductByName(String productName);

}
