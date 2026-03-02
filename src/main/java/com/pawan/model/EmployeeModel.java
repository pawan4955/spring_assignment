package com.pawan.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmployeeModel {

    @JsonProperty("empId")
    private Integer empId;

    @JsonProperty("empName")
    private String empName;

    @JsonProperty("empCity")
    private String empCity;

    @JsonProperty("empRole")
    private String empRole;

    @Override
	public String toString() {
		return "EmployeeModel [empId=" + empId + ", empName=" + empName + ", empCity=" + empCity + ", empRole="
				+ empRole + "]";
	}

	public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpCity() {
        return empCity;
    }

    public void setEmpCity(String empCity) {
        this.empCity = empCity;
    }

    public String getEmpRole() {
        return empRole;
    }

    public void setEmpRole(String empRole) {
        this.empRole = empRole;
    }
}