package com.pawan.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pawan.dao.EmployeeDao;
import com.pawan.entity.EmployeeEntity;
import com.pawan.model.EmployeeModel;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeserviceployeeImpl implements EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;
    
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public EmployeeModel addEmployee(EmployeeModel employeeModel) {
        EmployeeEntity entity = modelMapper.map(employeeModel, EmployeeEntity.class);
        EmployeeEntity savedEntity = employeeDao.addEmployee(entity);
        return modelMapper.map(savedEntity, EmployeeModel.class);
    }

    @Override
    public EmployeeModel getEmployeeById(Integer id) {
        Optional<EmployeeEntity> entityOpt = employeeDao.getEmployeeById(id);
        if(entityOpt.isPresent()) {
            return modelMapper.map(entityOpt.get(), EmployeeModel.class);
        }
        return null; 
    }

    @Override
    public EmployeeModel updateEmployee(Integer id, EmployeeModel employeeModel) {
       
        employeeModel.setEmpId(id); 
        EmployeeEntity entity = modelMapper.map(employeeModel, EmployeeEntity.class);
        EmployeeEntity updatedEntity = employeeDao.updateEmployee(entity);
        return modelMapper.map(updatedEntity, EmployeeModel.class);
    }

    @Override
    public void deleteEmployee(Integer id) {
        employeeDao.deleteEmployee(id);
    }

    @Override
    public List<EmployeeModel> getEmployeeByName(String name) {
        List<EmployeeEntity> entities = employeeDao.getEmployeeByName(name);
        return entities.stream()
                .map(entity -> modelMapper.map(entity, EmployeeModel.class))
                .toList();
    }

    @Override
    public List<EmployeeModel> getEmployeeByCity(String city) {
        List<EmployeeEntity> entities = employeeDao.getEmployeeByCity(city);
        return entities.stream()
                .map(entity -> modelMapper.map(entity, EmployeeModel.class))
                .toList();
    }
}