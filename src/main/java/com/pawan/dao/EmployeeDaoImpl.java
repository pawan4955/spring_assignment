package com.pawan.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.pawan.entity.EmployeeEntity;
import com.pawan.repository.EmployeeRepository;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDaoImpl implements EmployeeDao {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeEntity addEmployee(EmployeeEntity employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Optional<EmployeeEntity> getEmployeeById(Integer id) {
        return employeeRepository.findById(id);
    }

    @Override
    public EmployeeEntity updateEmployee(EmployeeEntity employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Integer id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public List<EmployeeEntity> getEmployeeByName(String name) {
  
        return employeeRepository.findByEmpName(name); 
    }

    @Override
    public List<EmployeeEntity> getEmployeeByCity(String city) {
      
        return employeeRepository.findByEmpCity(city); 
    }
}