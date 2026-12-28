package com.raghuraj.storemanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employeesdetails")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class employeeEntity {

    @Id
    private String employeeId;
    private String employeeName;
    private String employeeEmail;
    private String employeePhone;
    private String employeeRole;
}
