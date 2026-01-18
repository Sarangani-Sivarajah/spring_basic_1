package com.example.demo.controller;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service){
        this.service=service;
    }
    @PostMapping
    public ResponseEntity<Employee> create(@Valid @RequestBody Employee e){
        Employee created =service.create(e);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<Employee> getAll(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id){
        return service.getById(id);
    }
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e){
        return service.update(id,e);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "Deleted employee number= "+id;
    }
}
