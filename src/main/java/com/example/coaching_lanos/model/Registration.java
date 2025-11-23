package com.example.coaching_lanos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Registration {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	private String name;
	private String collageName;
	private String courseName;
	private String mobileNumber;
	private String email;
	private String aadharNumber;
	private String pinId;
	private String smaagrId;
	private String semester;
	private String yearOfStudy;
	private String branch;
	private Double fees;
	private Double totalScholarship;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCollageName() {
		return collageName;
	}
	public void setCollageName(String collageName) {
		this.collageName = collageName;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAadharNumber() {
		return aadharNumber;
	}
	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}
	public String getPinId() {
		return pinId;
	}
	public void setPinId(String pinId) {
		this.pinId = pinId;
	}
	public String getSmaagrId() {
		return smaagrId;
	}
	public void setSmaagrId(String smaagrId) {
		this.smaagrId = smaagrId;
	}
	public String getSemester() {
		return semester;
	}
	public void setSemester(String semester) {
		this.semester = semester;
	}
	public String getYearOfStudy() {
		return yearOfStudy;
	}
	public void setYearOfStudy(String yearOfStudy) {
		this.yearOfStudy = yearOfStudy;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public Double getFees() {
		return fees;
	}
	public void setFees(Double fees) {
		this.fees = fees;
	}
	public Double getTotalScholarship() {
		return totalScholarship;
	}
	public void setTotalScholarship(Double totalScholarship) {
		this.totalScholarship = totalScholarship;
	}
	@Override
	public String toString() {
		return "Registration [id=" + id + ", name=" + name + ", collageName=" + collageName + ", courseName="
				+ courseName + ", mobileNumber=" + mobileNumber + ", email=" + email + ", aadharNumber=" + aadharNumber
				+ ", pinId=" + pinId + ", smaagrId=" + smaagrId + ", semester=" + semester + ", yearOfStudy=" + yearOfStudy
				+ ", branch=" + branch + ", fees=" + fees + ", totalScholarship=" + totalScholarship + "]";
	}
	
	
	
}
