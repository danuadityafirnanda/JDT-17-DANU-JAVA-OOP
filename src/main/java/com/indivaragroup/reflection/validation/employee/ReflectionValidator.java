package com.indivaragroup.reflection.validation.employee;

import com.indivaragroup.exception.validation.employee.ValidationException;
import com.indivaragroup.inheritance.exam.company.Organization;

import java.lang.reflect.Field;

public class ReflectionValidator {

    public static void validate(Organization organization) throws Exception {
        Class<?> clazz = organization.getClass();

        Field nameField = clazz.getDeclaredField("inputName");
        Field ageField = clazz.getDeclaredField("inputAge");
        Field roleField = clazz.getDeclaredField("inputRole");

        nameField.setAccessible(true);
        ageField.setAccessible(true);
        roleField.setAccessible(true);

        String name = (String) nameField.get(organization);
        int age = (int) ageField.get(organization);
        String role = (String) roleField.get(organization);

        if (name == null || name.trim().isEmpty() || name.length() < 5) {
            throw new ValidationException("Validasi Gagal: Nama tidak boleh kosong dan minimal 5 karakter!");
        }

        if (role == null || role.trim().isEmpty()) {
            throw new ValidationException("Validasi Gagal: Role yang dilamar tidak boleh kosong!");
        }

        if (age < 20) {
            throw new ValidationException("Validasi Gagal: Umur tidak boleh di bawah 20 tahun!");
        }

        if (role.equalsIgnoreCase("Java Developer") && age < 20) {
            throw new ValidationException("Validasi Gagal: Role Java Developer minimal berusia 20 tahun!");
        }

        if (age > 35) {
            throw new ValidationException("Validasi Gagal: Umur maksimal untuk mendaftar adalah 35 tahun!");
        }
    }
}