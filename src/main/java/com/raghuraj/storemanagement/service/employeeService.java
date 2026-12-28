package com.raghuraj.storemanagement.service;

import java.util.List;

import com.raghuraj.storemanagement.model.employeeModel;

public interface employeeService {

    employeeModel addEmployee(employeeModel employee);
    List<employeeModel> readEmployee();
    employeeModel updateEmployee(employeeModel employee , String employeeId);
    boolean deleteEmployee(String employeeId);
    List<employeeModel> getEmployeeByRole(String employeeRole); 
    List<employeeModel> getEmployeeByName(String employeeRole); 

}
