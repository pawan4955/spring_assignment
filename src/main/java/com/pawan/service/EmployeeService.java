package com.pawan.service;

import com.pawan.model.EmployeeModel;
import java.util.List;

public interface EmployeeService {
    EmployeeModel addEmployee(EmployeeModel employeeModel);
    EmployeeModel getEmployeeById(Integer id);
    EmployeeModel updateEmployee(Integer id, EmployeeModel employeeModel);
    void deleteEmployee(Integer id);
    List<EmployeeModel> getEmployeeByName(String name);
    List<EmployeeModel> getEmployeeByCity(String city);
}