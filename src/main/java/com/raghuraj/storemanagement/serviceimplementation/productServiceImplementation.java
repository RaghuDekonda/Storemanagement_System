package com.raghuraj.storemanagement.serviceimplementation;

import java.util.ArrayList;
import java.util.List;
import com.raghuraj.storemanagement.repository.productRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raghuraj.storemanagement.entity.productEntity;
import com.raghuraj.storemanagement.model.productModel;
import com.raghuraj.storemanagement.service.productService;

@Service
public class productServiceImplementation implements productService {

    @Autowired
    private productRepository productRepository;

    @Override
    public productModel addProduct(productModel productModel) {
        normalizeProductData(productModel);
        productEntity productEntity = new productEntity();
        BeanUtils.copyProperties(productModel, productEntity);
        productEntity savedproduct = productRepository.save(productEntity);
        productModel response = new productModel();
        BeanUtils.copyProperties(savedproduct, response);
        return response;
    }

    private void normalizeProductData(productModel productModel) {
        if (productModel.getProductName() != null) {
            productModel.setProductName(productModel.getProductName().toUpperCase());
        }
        if (productModel.getProductPrice() != null) {
            productModel.setProductPrice(productModel.getProductPrice().toUpperCase());
        }
        if (productModel.getProductQuantity() != null) {
            productModel.setProductQuantity(productModel.getProductQuantity().toUpperCase());
        }
        if (productModel.getProductAddedBy() != null) {
            productModel.setProductAddedBy(productModel.getProductAddedBy().toUpperCase());
        }
    }

    @Override
    public productModel updateProduct(productModel productModel, Long productId) {

        productEntity existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));

        if (productModel.getProductName() != null) {
            existingProduct.setProductName(productModel.getProductName().toUpperCase());
        }
        if (productModel.getProductPrice() != null) {
            existingProduct.setProductPrice(productModel.getProductPrice().toUpperCase());
        }
        if (productModel.getProductQuantity() != null) {
            existingProduct.setProductQuantity(productModel.getProductQuantity().toUpperCase());
        }
        if (productModel.getProductAddedBy() != null) {
            existingProduct.setProductAddedBy(productModel.getProductAddedBy().toUpperCase());
        }

        // Convert the updated entity back to a model and return it
        productEntity updated = productRepository.save(existingProduct);
        productModel updatedresponse = new productModel();
        BeanUtils.copyProperties(updated, updatedresponse);
        return updatedresponse;

    }

    @Override
    public String deleteProductById(Long productId) {
        if (productRepository.existsById(productId)) {
            productRepository.deleteById(productId);
            return "Product deleted successfully.";
        } else {
            return "Product not found with ID: " + productId;
        }

    }

    @Override
    public String sellProduct(String productName, float quantity) {
        String normalizedProductName = productName != null ? productName.toUpperCase() : null;

        productEntity existingProduct = productRepository.findByProductName(normalizedProductName)
                .orElseThrow(() -> new RuntimeException("Product not found with name: " + normalizedProductName));

        float currentQuantity = Float.parseFloat(existingProduct.getProductQuantity());
        if (currentQuantity >= quantity) {
            existingProduct.setProductQuantity(String.valueOf(currentQuantity - quantity));
            productRepository.save(existingProduct);

            float amountToBePaid = Float.parseFloat(existingProduct.getProductPrice()) * quantity;

            float remainingQuantity = currentQuantity - quantity;
            return "Product added successfully. Remaining quantity: " + remainingQuantity + ". Amount to be paid: "
                    + amountToBePaid;
        }
        return "Insufficient quantity available for sale.";
    }

    @Override
    public List<productModel> getAllProducts() {
        List<productEntity> products = productRepository.findAll();
        List<productModel> productModels = new ArrayList<>();
        for (productEntity product : products) {
            productModel model = new productModel();
            BeanUtils.copyProperties(product, model);
            productModels.add(model);

        }
        return productModels;
    }

    @Override
    public productModel getProductById(Long productId) {
        productEntity existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));
        productModel response = new productModel();
        BeanUtils.copyProperties(existingProduct, response);
        return response;
    }

    @Override
    public productModel getProductByName(String productName) {
        productEntity existingProduct = productRepository.findByProductName(productName)
                .orElseThrow(() -> new RuntimeException("Product not found with name: " + productName));
        productModel response = new productModel();
        BeanUtils.copyProperties(existingProduct, response);
        return response;
    }

}
