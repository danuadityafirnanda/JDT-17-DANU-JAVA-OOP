package com.indivaragroup.annotations.validation.employee;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface MinAge {
    int value() default 20;
    String message() default "Umur belum mencukupi!";
}