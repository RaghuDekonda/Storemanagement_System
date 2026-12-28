package com.raghuraj.storemanagement.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class employeeModel {
    private String employeeId;
    private String employeeName;
    private String employeeEmail;
    private String employeePhone;
    private String employeeRole;
}
