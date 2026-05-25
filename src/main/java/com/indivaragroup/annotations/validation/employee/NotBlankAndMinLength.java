package com.indivaragroup.annotations.validation.employee;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface NotBlankAndMinLength {
    int min() default 1;
    String message() default "Input tidak valid!";
}