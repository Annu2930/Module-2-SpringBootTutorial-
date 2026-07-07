package com.codingshuttle.springbootwebtutorial.controllers;

import com.codingshuttle.springbootwebtutorial.dto.EmployeeDto;
import com.codingshuttle.springbootwebtutorial.entities.EmployeeEntity;
import com.codingshuttle.springbootwebtutorial.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

//    @GetMapping(path ="/getSecretMessage")
//    public String getMySuperSecretMessage(){
//        return "Secret Message: asdfal@#$DASD";
//    }
   private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{employeeId}")  //http://localhost:8080/employees/100 this is the path to get data from server . if we pass id 1, 100, 10 this get pass as 1, 100, 10
    public EmployeeDto getEmployeeById(@PathVariable(name ="employeeId") Long id) {
      return employeeService.getEmployeeById(id);
    }


    @GetMapping
    public List<EmployeeDto> getAllEmployees(@RequestParam(required = false, name = "inputAge") Integer age,
                                                @RequestParam(required = false) String sortBy ){
        return employeeService.getAllEmployees();


    }

    @PostMapping
    public EmployeeDto  createNewEmployee(@RequestBody EmployeeDto inputEmployee){
        return employeeService.createNewEmployee(inputEmployee);
    }

    @PutMapping
    public String updateEmployeeById(){
        return "Hello from PUT";
    }
}
