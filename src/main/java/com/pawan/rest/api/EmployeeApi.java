package com.pawan.rest.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.pawan.model.EmployeeModel;
import com.pawan.service.EmployeeService;
import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmployeeApi {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/add")
    public ResponseEntity<EmployeeModel> addEmployee(@RequestBody EmployeeModel employeeModel) {
        EmployeeModel savedEmployee = employeeService.addEmployee(employeeModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }

    @GetMapping("/getbyid/{empId}")
    public ResponseEntity<EmployeeModel> getEmployeeById(@PathVariable Integer empId) {
        EmployeeModel employee = employeeService.getEmployeeById(empId);
        if (employee != null) {
            return ResponseEntity.ok(employee);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    
    @PutMapping("/update/{empId}")
    public ResponseEntity<EmployeeModel> updateEmployee(@PathVariable Integer empId, @RequestBody EmployeeModel employeeModel) {
        EmployeeModel updatedEmployee = employeeService.updateEmployee(empId, employeeModel);
        return ResponseEntity.ok(updatedEmployee);
    }


    @DeleteMapping("/delete/{empId}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer empId) {
        employeeService.deleteEmployee(empId);
        return ResponseEntity.ok("Employee deleted successfully");
    }


    @GetMapping("/getbyname/{empName}")
    public ResponseEntity<List<EmployeeModel>> getEmployeeByName(@PathVariable String empName) {
        List<EmployeeModel> employees = employeeService.getEmployeeByName(empName);
        if (!employees.isEmpty()) {
            return ResponseEntity.ok(employees);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    
    @GetMapping("/getbycity/{empCity}")
    public ResponseEntity<List<EmployeeModel>> getEmployeeByCity(@PathVariable String empCity) {
        List<EmployeeModel> employees = employeeService.getEmployeeByCity(empCity);
        if (!employees.isEmpty()) {
            return ResponseEntity.ok(employees);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}