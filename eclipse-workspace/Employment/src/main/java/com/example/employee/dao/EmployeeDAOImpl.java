package com.example.employee.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.employee.model.Employee;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {
    
    @Autowired
    private JdbcTemplate jdbc;

    @Override
    public int save(Employee emp) {
        String sql = "INSERT INTO employee (name, department, salary) VALUES (?,?,?)";
        return jdbc.update(sql, emp.getName(), emp.getDepartment(), emp.getSalary());
    }

    @Override
    public List<Employee> getAll() {
        return jdbc.query("SELECT * FROM employee", (rs, n) -> {
            Employee e = new Employee();
            e.setId(rs.getInt("id"));
            e.setName(rs.getString("name"));
            e.setDepartment(rs.getString("department"));
            e.setSalary(rs.getDouble("salary"));
            return e;
        });
    }
    @Override
    public Employee getById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        return jdbc.queryForObject(sql, (rs, rowNum) -> {
            Employee e = new Employee();
            e.setId(rs.getInt("id"));
            e.setName(rs.getString("name"));
            e.setDepartment(rs.getString("department"));
            e.setSalary(rs.getDouble("salary"));
            return e;
        }, id);
    }

    @Override
    public int update(Employee emp) {
        String sql = "UPDATE employee SET name=?, department=?, salary=? WHERE id=?";
        return jdbc.update(sql, emp.getName(), emp.getDepartment(), emp.getSalary(), emp.getId());
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM employee WHERE id=?";
        return jdbc.update(sql, id);
    }


}
