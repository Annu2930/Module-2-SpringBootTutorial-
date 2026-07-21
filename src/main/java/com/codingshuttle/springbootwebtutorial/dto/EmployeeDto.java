package com.codingshuttle.springbootwebtutorial.dto;

import com.codingshuttle.springbootwebtutorial.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.sql.ast.tree.expression.OrderedSetAggregateFunctionExpression;

import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
   private Long id;
   @NotBlank(message = " name of the employee can not blank")
   @Size(min = 3, max = 10, message = "Number of characters in name should be in the same range: [3,10]")
   private String name;


   @Email(message = "email should be a valid email")
   private String email;

   @NotNull(message = "Age of the employee cannot be blank")
   @Max(value = 80, message = "Age cannot be greater than 80")
   @Min(value = 18, message = "Age of employee can not be less than 18")
   private Integer age;


   @NotBlank(message = "Role of the employee can not be blank")
   //@Pattern(regexp = "^(ADMIN|USER)$", message = "Role of Employee can be USER or ADMIN")
   @EmployeeRoleValidation
   private String role; //admin, user

   @NotNull(message = "Salary of employee should be not null ")
   @Positive(message = "Salary of employee should be positive")
   //@PositiveOrZero(message = "Salary of employee should be positive or zero")
   @Digits(integer = 6, fraction = 2, message = "The Salary can be in the fore xxxxx.y")
   @DecimalMax(value = "100000.99")
   @DecimalMin(value = "100.50")
   private Double Salary;

   @Past(message = "date should be PAST")
   private LocalDate dateOfJoining;

   @AssertTrue(message = "Employee should be active")
   @JsonProperty("isActive")
   private Boolean isActive;


}
