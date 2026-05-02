package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Userss
{

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	private String fullname;
	private String email;
	private long phone;
	private String dob;
	private String gender;
	private String username;
	private String langauge;
	//private String adharphoto;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getLangauge() {
		return langauge;
	}
	public void setLangauge(String langauge) {
		this.langauge = langauge;
	}
	@Override
	public String toString() {
		return "Userss [id=" + id + ", fullname=" + fullname + ", email=" + email + ", phone=" + phone + ", dob=" + dob
				+ ", gender=" + gender + ", username=" + username + ", langauge=" + langauge + "]";
	}

	
	
	
}
