package net.javaguide.service.impl;

import lombok.AllArgsConstructor;
import net.javaguide.dto.EmployeeDto;
import net.javaguide.entity.Employee;
import net.javaguide.exception.ResourceNotFoundException;
import net.javaguide.mapper.EmployeeMapper;
import net.javaguide.repository.EmployeeRepository;
import net.javaguide.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public  class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmplyee(employeeDto) ;
        Employee savedEmployee =  employeeRepository.save(employee);

        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee is not exist with the given id. "+id)) ;

        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> savedEmployees = employeeRepository.findAll();

        // Convert list of Employee to list of EmployeeDto
        List<EmployeeDto> employeeDtos = savedEmployees.stream()
                .map(EmployeeMapper::mapToEmployeeDto)
                .collect(Collectors.toList());

        return employeeDtos;
    }

    @Override
    public EmployeeDto updateEmployeeById(Long id, EmployeeDto updatedEmployee) {
        // first find the employee
        Employee employee =employeeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee not found with id "+id));

        // then do the update
//        employee.setId(updatedEmployee.getId());
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());

        // then save into db
        Employee savedEmployee = employeeRepository.save(employee);
        // finally return the response
        return EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto deleteById(Long id) {
        // 1. find the employee
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee with the given id is not found in the db :"+id));
        // 2. Delete the employee from the db
        employeeRepository.deleteById(id);
        // 3. Return the employee as the response
        return EmployeeMapper.mapToEmployeeDto(emp) ;
    }

}
