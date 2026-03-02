package com.pawan.dao;

import com.pawan.entity.EmployeeEntity;
import java.util.List;
import java.util.Optional;

public interface EmployeeDao {
    EmployeeEntity addEmployee(EmployeeEntity employee);
    Optional<EmployeeEntity> getEmployeeById(Integer id);
    EmployeeEntity updateEmployee(EmployeeEntity employee);
    void deleteEmployee(Integer id);
    List<EmployeeEntity> getEmployeeByName(String name);
    List<EmployeeEntity> getEmployeeByCity(String city);
}