package com.swappy.sp;

public class User {
	private String email;
	private String password;
	private String prn;
	private String name;
	private String gender;
	private String dept;
	private int count;

	public User(String email, String password, String prn, String name, String gender, String dept, int count) {
		this.email = email;
		this.password = password;
		this.prn = prn;
		this.name = name;
		this.dept = dept;
		this.gender = gender;
		this.count = count;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPrn() {
		return prn;
	}

	public void setPrn(String prn) {
		this.prn = prn;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public String getGender() {
		return gender;
	}

	public void setCount() {
		this.count++;
	}

	public int getCount() {
		return count;
	}

	@Override
	public String toString() {
		return "User [email=" + email + ", password=" + password + ", prn=" + prn + ", name=" + name + ", gender="
				+ gender + ", dept=" + dept + "]";
	}

}