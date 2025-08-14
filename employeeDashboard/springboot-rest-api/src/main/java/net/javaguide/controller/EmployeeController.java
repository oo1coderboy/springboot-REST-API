package net.javaguide.controller;

import lombok.AllArgsConstructor;
import net.javaguide.dto.EmployeeDto;
import net.javaguide.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@AllArgsConstructor
public class EmployeeController {

    private EmployeeService employeeService;

    // Build Add Employee Rest api
    @PostMapping
    public ResponseEntity<EmployeeDto> addEmplyee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto) ;
        return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
    }

    // Build Get Employee by Id
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long id) {

        EmployeeDto savedEmployee = employeeService.getEmployeeById(id) ;

        return new ResponseEntity<>(savedEmployee,HttpStatus.FOUND);
    }

    // Build Get Employee List
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> showEmployees(){
        List<EmployeeDto> savedEmployees = employeeService.getAllEmployee();
        return new ResponseEntity<>(savedEmployees,HttpStatus.OK) ;
    }

    // Build Update Employee by ID
    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@PathVariable("id") Long id,@RequestBody EmployeeDto employeeDto) {
        EmployeeDto employeeDto1 = employeeService.updateEmployeeById(id,employeeDto);

        return new ResponseEntity<>(employeeDto1,HttpStatus.CREATED);
    }

    // Build Delete Employee by ID
    @DeleteMapping("{id}")
    public ResponseEntity<EmployeeDto> deleteByID(@PathVariable("id") Long employeeID) {
        EmployeeDto deletedEmpl = employeeService.deleteById(employeeID);

        return ResponseEntity.ok(deletedEmpl);
    }
}
