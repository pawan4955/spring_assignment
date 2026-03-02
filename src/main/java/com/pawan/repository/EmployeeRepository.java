package com.pawan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pawan.entity.EmployeeEntity;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {
    
    List<EmployeeEntity> findByEmpName(String empName);

    List<EmployeeEntity> findByEmpCity(String empCity);
}