package com.raghuraj.storemanagement.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class productModel {
    private Long productId;
    private String productName;
    private String productPrice;
    private String productQuantity;
    private String productAddedBy;

}
