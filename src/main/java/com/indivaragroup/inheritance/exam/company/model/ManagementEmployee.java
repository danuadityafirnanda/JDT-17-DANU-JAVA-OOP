package com.indivaragroup.inheritance.exam.company.model;

import com.indivaragroup.interfacing.company.employee.ManagementEmployeeAction;

import java.math.BigDecimal;

public class ManagementEmployee extends Employee implements ManagementEmployeeAction {
    public ManagementEmployee(String name, int age) {
        super(name, age, new Role("Head / HRD", new BigDecimal("25000000")));
    }

    public void checkRetirement(Employee employee) {
        System.out.print("Pengecekan HRD untuk " + employee.getName() + ": ");
        if (employee.getAge() > 55) {
            System.out.println("Karyawan ini HARUS PENSIUN (Umur sudah " + employee.getAge() + " tahun).");
        } else {
            System.out.println("Karyawan ini BELUM WAKTUNYA PENSIUN.");
        }
    }
}