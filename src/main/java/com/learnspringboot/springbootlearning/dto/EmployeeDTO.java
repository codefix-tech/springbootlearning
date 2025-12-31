package com.learnspringboot.springbootlearning.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Required to fill : Name")
    @Size(min = 3 , max = 15 , message = "Number of characters in name should be in range: [3,15] ")
    private String name;

    @NotBlank(message = "Email of employee cannot be blank")
    @Email(message = "Email should be valid email")
    private String email;

    @NotNull(message = "Age of employee cannot be blank")
    @Max(value = 80 , message = "Age of employee cannot be greater than 80")
    @Min(value = 16 , message = "Age of employee cannot be less than 16")
    private Integer age;

    @NotBlank(message = "Role of employee cannot be blank")
    @Pattern(regexp = "^(ADMIN|USER)$" , message = "Role of employee can be USER OR ADMIN")
    private String role;

    @NotNull(message = "Salary of employee cannot be null")
    @Positive(message = "Salary of employee should be positive  ")
    @Digits(integer = 6 ,fraction = 3,message = "salary cannot greater than xxxxxx,yyy")
    @DecimalMax(value = "1000000.999")
    @DecimalMin(value = "100.999")
    private Double salary;

    @PastOrPresent(message = "date of joining cannot be in future ")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee should be active")
    @JsonProperty("isActive")
    private Boolean isActive;


}
