package com.example.employee.service;
import java.util.List;

import com.example.employee.model.Employee;

public interface EmployeeService {
    int addEmployee(Employee emp);
    List<Employee> listEmployees();
    Employee get(int id);
    int update(Employee emp);
    int delete(int id);
}
