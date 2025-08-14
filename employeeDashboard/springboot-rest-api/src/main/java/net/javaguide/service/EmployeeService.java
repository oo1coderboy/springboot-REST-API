package net.javaguide.service;

import net.javaguide.dto.EmployeeDto;
import java.util.List;

public interface EmployeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto) ;
    EmployeeDto getEmployeeById(Long id) ;
    List<EmployeeDto> getAllEmployee();
    EmployeeDto updateEmployeeById(Long id,EmployeeDto updatedEmployee);
    EmployeeDto deleteById(Long id);
}
