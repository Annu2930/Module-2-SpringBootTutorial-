package com.codingshuttle.springbootwebtutorial.controllers;

import com.codingshuttle.springbootwebtutorial.dto.EmployeeDto;
import com.codingshuttle.springbootwebtutorial.entities.EmployeeEntity;
import com.codingshuttle.springbootwebtutorial.repositories.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

//    @GetMapping(path ="/getSecretMessage")
//    public String getMySuperSecretMessage(){
//        return "Secret Message: asdfal@#$DASD";
//    }
   private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping(path = "/{employeeId}")  //http://localhost:8080/employees/100 this is the path to get data from server . if we pass id 1, 100, 10 this get pass as 1, 100, 10
    public EmployeeEntity getEmployeeById(@PathVariable(name ="employeeId") Long id) {
      return employeeRepository.findById(id).orElse(null);
    }


    @GetMapping
    public List<EmployeeEntity> getAllEmployees(@RequestParam(required = false, name = "inputAge") Integer age,
                                                @RequestParam(required = false) String sortBy ){
        return employeeRepository.findAll();


    }

    @PostMapping
    public EmployeeEntity  createNewEmployee(@RequestBody EmployeeEntity inputEmployee){
        return employeeRepository.save(inputEmployee);
    }

    @PutMapping
    public String updateEmployeeById(){
        return "Hello from PUT";
    }
}
