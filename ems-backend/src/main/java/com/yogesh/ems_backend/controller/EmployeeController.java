package com.yogesh.ems_backend.controller;

import com.yogesh.ems_backend.dto.EmployeeDto;
import com.yogesh.ems_backend.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    //build Add Employee Rest API
     @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
          EmployeeDto savedEmployeeDto = employeeService.createEmployee(employeeDto);
          return new ResponseEntity<>(savedEmployeeDto, HttpStatus.CREATED);
     }

     @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
          EmployeeDto employeeDto = employeeService.getEmployeeById(employeeId);
          return ResponseEntity.ok(employeeDto);
     }
   // build get All employees
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
          List<EmployeeDto> employeeDtos = employeeService.getAllEmployees();
          return  ResponseEntity.ok(employeeDtos);
    }

    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployeeId(@PathVariable("id") Long employeeId,
                                                        @RequestBody EmployeeDto updatedEmployeeDto){
          EmployeeDto updatedemployeeDto = employeeService.updateEmployee(employeeId, updatedEmployeeDto);
          return ResponseEntity.ok(updatedemployeeDto);

    }

    //built delete employee REST API
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId){

         employeeService.deleteEmployee(employeeId);

         return ResponseEntity.ok("Employee Deleted Successfully");
    }

}
