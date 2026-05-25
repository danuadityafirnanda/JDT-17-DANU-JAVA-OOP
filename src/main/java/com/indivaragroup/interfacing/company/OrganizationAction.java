package com.indivaragroup.interfacing.company;

import com.indivaragroup.inheritance.exam.company.model.Employee;

import java.util.List;

public interface OrganizationAction {
    void addEmployee(Employee employee);
    void displayStructure();
    List<Employee> getEmployeeList();

}
