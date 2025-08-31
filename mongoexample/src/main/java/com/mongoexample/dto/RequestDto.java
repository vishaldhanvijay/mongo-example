package com.mongoexample.dto;

public class RequestDto {
	private String name;
	private int age;
	private long phone;
	private String address;
	private String email;
	public RequestDto() {
		super();
	}
	public RequestDto(String name, int age, long phone, String address, String email) {
		super();
		this.name = name;
		this.age = age;
		this.phone = phone;
		this.address = address;
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "RequestDto [name=" + name + ", age=" + age + ", phone=" + phone + ", address=" + address + ", email="
				+ email + "]";
	}
	
}
