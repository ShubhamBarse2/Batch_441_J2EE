package com.tka;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customerInfo")
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cust_Id;

	@Column(nullable = false, length = 20)
	private String name;

	@Column(unique = true, nullable = false, length = 10)
	private long mobNo;

	@Column(unique = true)
	private String email;

	@Column(name = "city")
	private String address;

	private int age;

	public Customer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Customer(String name, long mobNo, String email, String address, int age) {
		super();
		this.name = name;
		this.mobNo = mobNo;
		this.email = email;
		this.address = address;
		this.age = age;
	}

	public int getCust_Id() {
		return cust_Id;
	}

	public void setCust_Id(int cust_Id) {
		this.cust_Id = cust_Id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getMobNo() {
		return mobNo;
	}

	public void setMobNo(long mobNo) {
		this.mobNo = mobNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Customer [cust_Id=" + cust_Id + ", name=" + name + ", mobNo=" + mobNo + ", email=" + email
				+ ", address=" + address + "]";
	}

}
