package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.dao.EmployeeDAO;
import com.example.employee.model.Employee;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDAO dao;
    
    @Override
    public Employee get(int id) {
        return dao.getById(id);
    }

    @Override
    public int update(Employee emp) {
        return dao.update(emp);
    }

    @Override
    public int delete(int id) {
        return dao.delete(id);
    }
    public int addEmployee(Employee emp) {
        return dao.save(emp);
    }

    public List<Employee> listEmployees() {
        return dao.getAll();
    }
}
