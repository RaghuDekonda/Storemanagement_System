package com.raghuraj.storemanagement.repository;

import com.raghuraj.storemanagement.entity.productEntity;
import com.raghuraj.storemanagement.model.productModel;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface productRepository extends JpaRepository<productEntity, Long> {

    Optional<productEntity> findByProductName(String productName);

}
