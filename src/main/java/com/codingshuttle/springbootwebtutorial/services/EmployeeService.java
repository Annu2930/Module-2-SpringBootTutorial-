package com.codingshuttle.springbootwebtutorial.services;

import com.codingshuttle.springbootwebtutorial.dto.EmployeeDto;
import com.codingshuttle.springbootwebtutorial.entities.EmployeeEntity;
import com.codingshuttle.springbootwebtutorial.exceptions.ResourceNotFoundException;
import com.codingshuttle.springbootwebtutorial.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }




    public Optional<EmployeeDto> getEmployeeById(Long id) {

//        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(id);
//
//        return employeeEntity.map(employeeEntity1 ->  modelMapper.map(employeeEntity1, EmployeeDto.class));
          return employeeRepository.findById(id).map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class));
    }



    public List<EmployeeDto> getAllEmployees() {
             List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
            return  employeeEntities
                     .stream()
                     .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDto.class))
                     .collect(Collectors.toList());
    }

    public EmployeeDto createNewEmployee(EmployeeDto inputEmployee) {
        // to check if user Is admin
        //  log something
         EmployeeEntity toSaveEntity = modelMapper.map(inputEmployee, EmployeeEntity.class);
          EmployeeEntity savedEmployeeEntity = employeeRepository.save(toSaveEntity);
          return modelMapper.map(savedEmployeeEntity, EmployeeDto.class);
    }


    public EmployeeDto updateEmployeeById(Long employeeId, EmployeeDto employeeDto) {
         isExistByEmployeeId(employeeId);
        EmployeeEntity employeeEntity = modelMapper.map(employeeDto, EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDto.class);
    }


    public void isExistByEmployeeId(Long employeeId) {
        boolean exists = employeeRepository.existsById(employeeId);
        if (!exists) throw new ResourceNotFoundException("Employee not found " + " with id:" + employeeId );
    }

    public boolean deleteEmployeeById(Long employeeId) {
         isExistByEmployeeId(employeeId);
        employeeRepository.deleteById(employeeId);
        return true;
    }



    public EmployeeDto updatePartialEmployeeById(Long employeeId, Map<String, Object> updates) {
        isExistByEmployeeId(employeeId);
       EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();
       updates.forEach((key, value) -> {
         Field fieldToBeUpdated = ReflectionUtils.findField(EmployeeEntity.class, key);
         fieldToBeUpdated.setAccessible(true);
         ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);

       });
       return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDto.class);
    }
}
