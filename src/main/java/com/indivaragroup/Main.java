package com.indivaragroup;

import com.indivaragroup.exception.validation.employee.ValidationException;
import com.indivaragroup.inheritance.exam.company.model.Employee;
import com.indivaragroup.inheritance.exam.company.model.ManagementEmployee;
import com.indivaragroup.inheritance.exam.company.model.Role;
import com.indivaragroup.inheritance.exam.company.Organization;
import com.indivaragroup.reflection.validation.employee.ReflectionValidator;
import com.indivaragroup.polimorphism.traditional.food.stall.TegalFoodStall;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage.Tea;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage.Coffee;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.beverage.Juice;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.food.Fritter;
import com.indivaragroup.polimorphism.traditional.food.stall.menu.food.Meat;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    static void companyEmployee(){
        Scanner scanner = new Scanner(System.in);
        Organization organization = new Organization();

        ManagementEmployee hrd = new ManagementEmployee("Anton", 40);
        organization.addEmployee(hrd);

        Role seniorRole = new Role("Senior", new BigDecimal("10000000"));
        Employee oldEmployee = new Employee("Budi", 58, seniorRole);
        organization.addEmployee(oldEmployee);

        organization.displayStructure();

        boolean isRunning = true;
        System.out.println("\n==========SISTEM PENDAFTARAN KARYAWAN PT JDT 17 MAJU SEJAHTERA MANDIRI=======");

        while (isRunning) {
            try {
                System.out.println("\n[ Form Input Karyawan Baru ]");
                System.out.print("1. Masukkan Nama Karyawan    : ");
                String name = scanner.nextLine();

                System.out.print("2. Masukkan Umur (Angka)     : ");
                int age = Integer.parseInt(scanner.nextLine());

                System.out.print("3. Masukkan Role/Posisi      : ");
                String role = scanner.nextLine();

                organization.setTemporaryInput(name, age, role);
                ReflectionValidator.validate(organization);
                organization.convertInputToEmployee();

            } catch (NumberFormatException e) {
                System.err.println("\n[ERROR INPUT] Umur harus berupa angka bulat yang valid!");
            } catch (ValidationException e) {
                System.err.println("\n[ERROR VALIDASI] " + e.getMessage());
            } catch (Exception e) {
                System.err.println("\n[ERROR SISTEM] Terjadi kesalahan: " + e.getMessage());
            }

            System.out.print("\nTambah Karyawan Lagi? (Y/N) : ");
            String lanjut = scanner.nextLine();
            if (lanjut.equalsIgnoreCase("N")) {
                isRunning = false;
            }
        }

        organization.displayStructure();

        System.out.println("\n====================CEK STATUS PENSIUN KARYAWAN======================");

        if (organization.getEmployeeList().isEmpty()) {
            System.out.println("Tidak ada data karyawan untuk diuji.");
        } else {
            for (Employee emp : organization.getEmployeeList()) {
                hrd.checkRetirement(emp);
            }
        }

        scanner.close();
    }

    static void tegalFoodStall(){
        TegalFoodStall warungTegal = new TegalFoodStall();

        warungTegal.addMenuItem(new Meat("Ayam", new BigDecimal("15000"), new BigDecimal("2000"), BigDecimal.ZERO));
        warungTegal.addMenuItem(new Meat("Ikan", new BigDecimal("18000"), new BigDecimal("2000"), BigDecimal.ZERO));
        warungTegal.addMenuItem(new Meat("Sapi", new BigDecimal("25000"), new BigDecimal("2000"), BigDecimal.ZERO));

        warungTegal.addMenuItem(new Fritter("Bakwan", new BigDecimal("2000")));
        warungTegal.addMenuItem(new Fritter("Tahu", new BigDecimal("2000")));

        warungTegal.addMenuItem(new Tea("Teh Manis / Tawar", new BigDecimal("4000"), new BigDecimal("1000"), new BigDecimal("1000"), new BigDecimal("500")));
        warungTegal.addMenuItem(new Tea("Teh Lemon", new BigDecimal("6000"), new BigDecimal("1000"), new BigDecimal("1000"), new BigDecimal("500")));

        warungTegal.addMenuItem(new Coffee("Kopi Susu", new BigDecimal("12000"), new BigDecimal("2000"), new BigDecimal("1000"), new BigDecimal("500")));
        warungTegal.addMenuItem(new Coffee("Kopi Hitam", new BigDecimal("10000"), new BigDecimal("2000"), new BigDecimal("1000"), new BigDecimal("500")));

        warungTegal.addMenuItem(new Juice("Jus Jeruk", new BigDecimal("15000"), new BigDecimal("1000"), new BigDecimal("500")));
        warungTegal.addMenuItem(new Juice("Jus Alpukat", new BigDecimal("18000"), new BigDecimal("1000"), new BigDecimal("500")));

        warungTegal.showMenu();
    }

    public static void main(String[] args) {
        tegalFoodStall();
        companyEmployee();
    }
}