package com.example.employee.dao;
import java.util.List;

import com.example.employee.model.Employee;

public interface EmployeeDAO {
    int save(Employee emp);
    List<Employee> getAll();
    Employee getById(int id);
    int update(Employee emp);
    int delete(int id);
	
}
