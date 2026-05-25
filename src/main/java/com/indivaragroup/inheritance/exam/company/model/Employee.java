package com.indivaragroup.inheritance.exam.company.model;

import com.indivaragroup.interfacing.company.employee.EmployeeAction;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Employee implements EmployeeAction {
    protected String name;
    protected int age;
    protected Role role;

    public Employee(String name, int age, Role role) {
        this.name = (name != null) ? name.toUpperCase() : "";
        this.age = age;
        this.role = role;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public Role getRole() { return role; }

    public void getEmployeeDetails() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        DecimalFormat currencyFormat = new DecimalFormat("#,###", symbols);

        System.out.println("Nama     : " + this.name);
        System.out.println("Umur     : " + this.age + " Tahun");
        System.out.println("Posisi   : " + this.role.getPositionName());
        System.out.println("Gaji     : " + currencyFormat.format(this.role.getTargetSalary()));
    }
}