package com.example.coaching_lanos.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Enquiry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String studentName;
	private String contectNumber;
	private String courseInterested;
	private LocalDate enquiryDte = LocalDate.now();
	private String status;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getContectNumber() {
		return contectNumber;
	}
	public void setContectNumber(String contectNumber) {
		this.contectNumber = contectNumber;
	}
	public String getCourseInterested() {
		return courseInterested;
	}
	public void setCourseInterested(String courseInterested) {
		this.courseInterested = courseInterested;
	}
	public LocalDate getEnquiryDte() {
		return enquiryDte;
	}
	public void setEnquiryDte(LocalDate enquiryDte) {
		this.enquiryDte = enquiryDte;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Enquiry [id=" + id + ", studentName=" + studentName + ", contectNumber=" + contectNumber
				+ ", courseInterested=" + courseInterested + ", enquiryDte=" + enquiryDte + ", status=" + status + "]";
	}

}
