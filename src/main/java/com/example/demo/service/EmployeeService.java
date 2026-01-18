package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.exception.EmployeeNotFoundException;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    public final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo){
        this.repo=repo;
    }
    public Employee create(Employee e){
        e.setId(null);
        return repo.save(e);
    }
    public List<Employee> getAll(){
        return repo.findAll();
    }
    public Employee getById(Long id){
        return repo.findById(id).orElseThrow(()->new EmployeeNotFoundException(id));
    }
    public Employee update(Long id, Employee updated){
        Employee existing = getById(id);
        existing.setName(updated.getName());
        existing.setSalary(updated.getSalary());
        return repo.save(existing);
    }
    public void delete(Long id){
        repo.deleteById(id);
    }
}
