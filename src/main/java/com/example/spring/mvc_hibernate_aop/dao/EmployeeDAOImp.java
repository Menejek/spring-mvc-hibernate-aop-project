package com.example.spring.mvc_hibernate_aop.dao;


import com.example.spring.mvc_hibernate_aop.entity.Employee;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOImp implements EmployeeDAO{
    @Override
    public void saveEmployee(Employee employee) {
        entityManager.merge(employee);
    }

    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public List<Employee> getAllEmployees() {
        //List<Employee> allEmployees = entityManager.createQuery("from Employee", Employee.class).getResultList() ;


        TypedQuery<Employee> query = entityManager.createQuery("from Employee", Employee.class);
        List<Employee> allEmployees = query.getResultList();

        return  allEmployees;
    }

    @Override
    @Transactional
    public Employee getEmployee(int id) {
        Employee employee = entityManager.find(Employee.class, id);
        return employee;
    }

    @Override
    @Transactional
    public void deleteEmployee(int id) {
        Query query = entityManager.createQuery("delete from Employee where id = :employeeId");
        query.setParameter("employeeId", id);
        query.executeUpdate();
    }
}
