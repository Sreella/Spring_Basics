package com.spring.setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
public class Employee
{
	private String employeeName;
	private int empId;
	private Address address;
	
	
	public String getEmployeeName() {
		return employeeName;
	}
	@Value("${employee.employeeName}")
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public int getEmpId() {
		return empId;
	}
	@Value("${employee.empId}")
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	
	public Address getAddress() {
		return address;
	}
	@Autowired
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Employee [employeeName=" + employeeName + ", empId=" + empId + ", address=" + address + "]";
	}
	
}