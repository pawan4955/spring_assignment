
package com.pawan.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement
public record EmployeeVD(Integer empId, String empName, String empCity, String empRole) {}