package com.indivaragroup.inheritance.exam.company.model;

import java.math.BigDecimal;

public class Role {
    private String positionName;
    private BigDecimal targetSalary;

    public Role(String positionName, BigDecimal targetSalary) {
        this.positionName = positionName;
        this.targetSalary = targetSalary;
    }

    public String getPositionName() { return positionName; }
    public BigDecimal getTargetSalary() { return targetSalary; }
}