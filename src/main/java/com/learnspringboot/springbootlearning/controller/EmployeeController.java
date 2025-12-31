package com.learnspringboot.springbootlearning.controller;


import com.learnspringboot.springbootlearning.dto.EmployeeDTO;
import com.learnspringboot.springbootlearning.entities.EmployeeEntity;
import com.learnspringboot.springbootlearning.repositories.EmployeeRepository;
import com.learnspringboot.springbootlearning.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

 //   @GetMapping(path = "/learn")
   // public String learning(){
     //   return "springBoots";
   // }

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/{employeeID}")
    public EmployeeDTO getEmployeeId(@PathVariable(name="employeeId") Long id){
        return employeeService.getEmployeeId(id);
    }

    @GetMapping
    public List<EmployeeDTO> getEmployeeId(@RequestParam(required = false,name = "inputAge") Integer age,
                                              @RequestParam(required = false)String sortBy){
        return employeeService.getAllEmployees();
    }
    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody @Valid EmployeeDTO inputEmployee){
       // EmployeeDTO savedEmployee = employeeService.createNewEmployee(inputEmployee);
        return employeeService.createNewEmployee(inputEmployee);
    }

    @PutMapping(path = "/{employeeId}")
    public EmployeeDTO updateEmployeeById(@RequestBody EmployeeDTO employeeDTO ,@PathVariable Long employeeId){
        return employeeService.updateEmployeeById(employeeId,employeeDTO);
    }

    @DeleteMapping(path = "/{employeeId}")
    public boolean deleteEmployeeById(@PathVariable Long employeeId){
        return employeeService.deleteEmployeeById(employeeId);
    }

   // @PatchMapping(path = "/{employeeId}")
   // public EmployeeDTO updatePatchEmployeeById(@RequestBody Map<String, Object> updates,
     //                                          @PathVariable Long employeeId){
      //  return employeeService.updatePatchEmployeeById(employeeId,updates);
    //}



}

