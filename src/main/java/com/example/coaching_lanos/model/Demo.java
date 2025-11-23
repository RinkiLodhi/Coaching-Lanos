package com.example.coaching_lanos.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Demo {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	   private Long id;
	    private String studentName;
	    private String courseName;
	    private LocalDate demoDate;
	    private String feedback;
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
		public String getCourseName() {
			return courseName;
		}
		public void setCourseName(String courseName) {
			this.courseName = courseName;
		}
		public LocalDate getDemoDate() {
			return demoDate;
		}
		public void setDemoDate(LocalDate demoDate) {
			this.demoDate = demoDate;
		}
		public String getFeedback() {
			return feedback;
		}
		public void setFeedback(String feedback) {
			this.feedback = feedback;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		@Override
		public String toString() {
			return "Demo [id=" + id + ", studentName=" + studentName + ", courseName=" + courseName + ", demoDate="
					+ demoDate + ", feedback=" + feedback + ", status=" + status + "]";
		}
	    
	    


}
