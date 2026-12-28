package com.raghuraj.storemanagement.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.raghuraj.storemanagement.entity.employeeEntity;

@Repository
public interface employeeRepository extends JpaRepository<employeeEntity, String> {

    Optional<employeeEntity> findFirstByEmployeeIdStartingWithOrderByEmployeeIdDesc(String prefix);

    List<employeeEntity> findByEmployeeRole(String employeeRole);

    List<employeeEntity> findByEmployeeName(String employeeName);
}
