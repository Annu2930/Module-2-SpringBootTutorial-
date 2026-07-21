package com.codingshuttle.springbootwebtutorial.controllers;

import com.codingshuttle.springbootwebtutorial.dto.EmployeeDto;
import com.codingshuttle.springbootwebtutorial.exceptions.ResourceNotFoundException;
import com.codingshuttle.springbootwebtutorial.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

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
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable(name ="employeeId") Long id) {
     Optional<EmployeeDto>  employeeDto = employeeService.getEmployeeById(id);
      return  employeeDto
             .map(employeeDto1 -> ResponseEntity.ok(employeeDto1))
              .orElseThrow(() -> new ResourceNotFoundException("Employee with id " + id + " not found"));
    }



    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(@RequestParam(required = false, name = "inputAge") Integer age,
                                                @RequestParam(required = false) String sortBy ){
        return ResponseEntity.ok(employeeService.getAllEmployees());


    }

    @PostMapping
    public ResponseEntity<EmployeeDto>  createNewEmployee(@RequestBody @Valid EmployeeDto inputEmployee){
        EmployeeDto savedEmployee = employeeService.createNewEmployee(inputEmployee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@RequestBody @Valid EmployeeDto employeeDto, @PathVariable Long employeeId){
        return  ResponseEntity.ok(employeeService.updateEmployeeById(employeeId, employeeDto));
    }

     @DeleteMapping(path = "/{employeeId}")
     public ResponseEntity<Boolean>  deleteEmployeeById( @PathVariable Long employeeId){
         boolean gotDeleted = employeeService.deleteEmployeeById(employeeId);
         return ResponseEntity.notFound().build();
     }

     @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDto> updatePartialEmployeeById(@RequestBody Map<String, Object> updates,
                                                 @PathVariable Long employeeId){
        EmployeeDto employeeDto = employeeService.updatePartialEmployeeById(employeeId, updates);
        if(employeeDto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeeDto);
     }
}
