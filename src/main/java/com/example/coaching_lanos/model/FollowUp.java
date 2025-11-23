package com.example.coaching_lanos.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class FollowUp {
	  @Id
	   @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private Long enquiryId;
	    private LocalDate followUpDate;
	    private String remarks;
	    private String status;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getEnquiryId() {
			return enquiryId;
		}
		public void setEnquiryId(Long enquiryId) {
			this.enquiryId = enquiryId;
		}
		public LocalDate getFollowUpDate() {
			return followUpDate;
		}
		public void setFollowUpDate(LocalDate followUpDate) {
			this.followUpDate = followUpDate;
		}
		public String getRemarks() {
			return remarks;
		}
		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		@Override
		public String toString() {
			return "FollowUp [id=" + id + ", enquiryId=" + enquiryId + ", followUpDate=" + followUpDate + ", remarks="
					+ remarks + ", status=" + status + "]";
		} 
	    
	    

}
