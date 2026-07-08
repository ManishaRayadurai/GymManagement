package com.gym.bean;

public class Member {
	private String memberID ; 
	 private String fullName;
	 private String dob ;
	 private String phone; 
	 private String email; 
	 private String status ;
	public Member(String memberID, String fullName, String dob, String phone, String email, String status) {
		this.memberID = memberID;
		this.fullName = fullName;
		this.dob = dob;
		this.phone = phone;
		this.email = email;
		this.status = status;
	}
	 public String getMemberID() {
		 return memberID;
	 }
	 public void setMemberID(String memberID) {
		 this.memberID = memberID;
	 }
	 public String getFullName() {
		 return fullName;
	 }
	 public void setFullName(String fullName) {
		 this.fullName = fullName;
	 }
	 public String getDob() {
		 return dob;
	 }
	 public void setDob(String dob) {
		 this.dob = dob;
	 }
	 public String getPhone() {
		 return phone;
	 }
	 public void setPhone(String phone) {
		 this.phone = phone;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public String getStatus() {
		 return status;
	 }
	 public void setStatus(String status) {
		 this.status = status;
	 }
}
