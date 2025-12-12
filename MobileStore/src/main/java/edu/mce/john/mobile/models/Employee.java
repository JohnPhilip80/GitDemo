package edu.mce.john.mobile.models;

public class Employee {
    private Long EmpNo;
    private String EmpName;

    public Employee(Long empNo, String empName) {
        EmpNo = empNo;
        EmpName = empName;
    }

    public Long getEmpNo() {
        return EmpNo;
    }

    public void setEmpNo(Long empNo) {
        EmpNo = empNo;
    }

    public String getEmpName() {
        return EmpName;
    }

    public void setEmpName(String empName) {
        EmpName = empName;
    }
}
