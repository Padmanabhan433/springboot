package com.tns.SpringBootEmployeeManagement.service.impl;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.tns.SpringBootEmployeeManagement.entity.Employee;
import com.tns.SpringBootEmployeeManagement.repository.EmployeeRepository;
import com.tns.SpringBootEmployeeManagement.service.EmployeeService;
 
@Service
public class EmployeeServiceImpl implements EmployeeService {
 
    @Autowired
    private EmployeeRepository repository;
 
    @Override
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }
 
    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
 
    @Override
    public Employee getEmployeeById(Integer id) {
        return repository.findById(id).orElse(null);
    }
 
    @Override
    public Employee updateEmployee(Integer id, Employee employee) {
 
        Employee existingEmployee = repository.findById(id).orElse(null);
 
        if (existingEmployee != null) {
            existingEmployee.setEmployeeName(employee.getEmployeeName());
            existingEmployee.setDepartment(employee.getDepartment());
            existingEmployee.setSalary(employee.getSalary());
 
            return repository.save(existingEmployee);
        }
 
        return null;
    }
 
    @Override
    public void deleteEmployee(Integer id) {
        repository.deleteById(id);
    }
}
