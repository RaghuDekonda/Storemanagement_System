package com.raghuraj.storemanagement.serviceimplementation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raghuraj.storemanagement.contants.contants;
import com.raghuraj.storemanagement.entity.employeeEntity;
import com.raghuraj.storemanagement.model.employeeModel;
import com.raghuraj.storemanagement.repository.employeeRepository;
import com.raghuraj.storemanagement.service.employeeService;

@Service
public class employeeServiceImplementation implements employeeService {

    @Autowired
    private employeeRepository employeeRepository;

    @Override
    public employeeModel addEmployee(employeeModel employee) {
        normalizeEmployeeData(employee);
        employeeEntity emp = new employeeEntity();
        BeanUtils.copyProperties(employee, emp);
        emp.setEmployeeId(generateEmployeeId());
        employeeEntity saved = employeeRepository.save(emp);
        employeeModel response = new employeeModel();
        BeanUtils.copyProperties(saved, response);
        return response;
    }

    private void normalizeEmployeeData(employeeModel employee) {
        if (employee.getEmployeeName() != null) {
            employee.setEmployeeName(employee.getEmployeeName().toUpperCase());
        }
        if (employee.getEmployeeEmail() != null) {
            employee.setEmployeeEmail(employee.getEmployeeEmail().toUpperCase());
        }
        if (employee.getEmployeePhone() != null) {
            employee.setEmployeePhone(employee.getEmployeePhone().toUpperCase());
        }
        if (employee.getEmployeeRole() != null) {
            employee.setEmployeeRole(employee.getEmployeeRole().toUpperCase());
        }
    }

    private String generateEmployeeId() {
        String companyName = contants.storeName;
        // Generate a prefix based on the company name
        StringBuilder prefixBuilder = new StringBuilder();
        for (String word : companyName.trim().split("\\s+")) {
            if (!word.isBlank()) {
                prefixBuilder.append(Character.toUpperCase(word.charAt(0)));
            }
        }
        // Generate Employee ID based on the prefix and the last employee ID in the
        // database
        String newCompanyName;
        if (prefixBuilder.length() > 0) {
            newCompanyName = prefixBuilder.toString();
        } else {
            newCompanyName = companyName.toUpperCase();
        }
        Optional<employeeEntity> lastEmployee = employeeRepository
                .findFirstByEmployeeIdStartingWithOrderByEmployeeIdDesc(newCompanyName);
        int nextSequence = 1;
        if (lastEmployee.isPresent()) {
            String lastId = lastEmployee.get().getEmployeeId();
            String numericPart = lastId.substring(newCompanyName.length());
            try {
                nextSequence = Integer.parseInt(numericPart) + 1;
            } catch (NumberFormatException e) {
                nextSequence = 1;
            }
        }
        return newCompanyName + String.format("%03d", nextSequence);
    }

    @Override
    public List<employeeModel> readEmployee() {
        List<employeeEntity> employees = employeeRepository.findAll();
        List<employeeModel> emp = new ArrayList<>();
        for (employeeEntity employee : employees) {
            employeeModel model = new employeeModel();
            BeanUtils.copyProperties(employee, model);
            emp.add(model);
        }
        return emp;
    }

    @Override
    public employeeModel updateEmployee(employeeModel employee, String employeeId) {
        employeeEntity existingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + employeeId));
        if (employee.getEmployeeName() != null) {
            existingEmployee.setEmployeeName(employee.getEmployeeName().toUpperCase());
        }
        if (employee.getEmployeeEmail() != null) {
            existingEmployee.setEmployeeEmail(employee.getEmployeeEmail().toUpperCase());
        }
        if (employee.getEmployeePhone() != null) {
            existingEmployee.setEmployeePhone(employee.getEmployeePhone().toUpperCase());
        }
        if (employee.getEmployeeRole() != null) {
            existingEmployee.setEmployeeRole(employee.getEmployeeRole().toUpperCase());
        }

        employeeEntity updated = employeeRepository.save(existingEmployee);
        employeeModel response = new employeeModel();
        BeanUtils.copyProperties(updated, response);
        return response;
    }

    @Override
    public boolean deleteEmployee(String employeeId) {
        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            return true;
        }
        return false;
    }

    @Override
    public List<employeeModel> getEmployeeByRole(String employeeRole) {
        List<employeeEntity> employees = employeeRepository.findByEmployeeRole(employeeRole);
        List<employeeModel> emp = new ArrayList<>();
        for (employeeEntity employee : employees) {
            if (employee.getEmployeeRole().equalsIgnoreCase(employeeRole)) {
                employeeModel model = new employeeModel();
                BeanUtils.copyProperties(employee, model);
                emp.add(model);
            }
        }
        return emp;

    }

    @Override
    public List<employeeModel> getEmployeeByName(String employeeName) {
        List<employeeEntity> employees = employeeRepository.findByEmployeeName(employeeName);
        List<employeeModel> emp = new ArrayList<>();
        for (employeeEntity employee : employees) {
            if (employee.getEmployeeName().equalsIgnoreCase(employeeName)) {
                employeeModel model = new employeeModel();
                BeanUtils.copyProperties(employee, model);
                emp.add(model);
            }
        }
        return emp;

    }

}
