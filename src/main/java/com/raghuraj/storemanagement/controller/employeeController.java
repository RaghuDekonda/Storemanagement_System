package com.raghuraj.storemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raghuraj.storemanagement.model.employeeModel;
import com.raghuraj.storemanagement.service.employeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/employees")
public class employeeController {

    @Autowired
    employeeService employeeService;

    @PostMapping("add")
    public employeeModel addEmployee(@RequestBody employeeModel employee) {
        return employeeService.addEmployee(employee);
    }

    @PostMapping("update/{employeeID}")
    public employeeModel postMethodName(@RequestBody employeeModel entity, @PathVariable String employeeID) {
        return employeeService.updateEmployee(entity, employeeID.toUpperCase());
    }

    @PostMapping("delete/{employeeID}")
    public String deleteEmployee(@PathVariable String employeeID) {
        if (employeeService.deleteEmployee(employeeID.toUpperCase())) {
            return "Deleted successfully " + employeeID;
        }
        return "Error while deleting";
    }

    @GetMapping("read/readAll")
    public List<employeeModel> readALL() {
        return employeeService.readEmployee();
    }

    @GetMapping("read/byRole/{role}")
    public List<employeeModel> getEmployeeByRole(@PathVariable String role) {
        return employeeService.getEmployeeByRole(role);
    }

    @GetMapping("read/byName/{name}")
    public List<employeeModel> getEmployeeByName(@PathVariable String name) {
        return employeeService.getEmployeeByName(name);
    }

}
