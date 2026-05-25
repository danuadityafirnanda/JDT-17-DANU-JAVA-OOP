package com.indivaragroup.inheritance.exam.company;

import com.indivaragroup.exception.validation.employee.ValidationException;
import com.indivaragroup.inheritance.exam.company.model.Employee;
import com.indivaragroup.inheritance.exam.company.model.Role;
import com.indivaragroup.interfacing.company.OrganizationAction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Organization implements OrganizationAction {
    private final String companyName = "PT JDT 17 MAJU SEJAHTERA MANDIRI";
    private List<Employee> employeeList = new ArrayList<>();

    private String inputName;
    private int inputAge;
    private String inputRole;

    public void setTemporaryInput(String name, int age, String role) {
        this.inputName = name;
        this.inputAge = age;
        this.inputRole = role;
    }

    public String getInputRole() { return inputRole; }
    public int getInputAge() { return inputAge; }

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    public void convertInputToEmployee() throws ValidationException {
        Employee newEmployee;

        if (inputAge >= 20 && inputAge <= 25) {
            Role juniorRole = new Role("Junior", new BigDecimal("6000000"));
            newEmployee = new Employee(inputName, inputAge, juniorRole);
        } else if (inputAge > 25 && inputAge <= 35) {
            Role seniorRole = new Role("Senior", new BigDecimal("10000000"));
            newEmployee = new Employee(inputName, inputAge, seniorRole);
        } else {
            throw new ValidationException("Sistem Gagal: Kategori umur tidak masuk ke rentang yang diizinkan organisasi (20-35 tahun).");
        }

        employeeList.add(newEmployee);
        System.out.println("\n>> SUKSES: Karyawan " + newEmployee.getName() + " berhasil terdaftar.");
    }

    public void displayStructure() {
        System.out.println("\n============DAFTAR KARYAWAN" + companyName + "============");

        if (employeeList.isEmpty()) {
            System.out.println("Belum ada karyawan yang terdaftar.");
            System.out.println("=========================================================================");
            return;
        }

        for (Employee emp : employeeList) {
            emp.getEmployeeDetails();
            System.out.println("=========================================================================");
        }
    }

    public List<Employee> getEmployeeList() {
        return this.employeeList;
    }
}