package com.gym.bean;
public class Membership {
	   private int membershipId;
	    private String memberId;
	    private String membershipType;
	    private String startDate;
	    private String endDate;
	    private String status;
		public Membership(int membershipId, String memberId, String membershipType, String startDate, String endDate,
				String status) {
			this.membershipId = membershipId;
			this.memberId = memberId;
			this.membershipType = membershipType;
			this.startDate = startDate;
			this.endDate = endDate;
			this.status = status;
		}
		public int getMembershipId() {
			return membershipId;
		}
		public void setMembershipId(int membershipId) {
			this.membershipId = membershipId;
		}
		public String getMemberId() {
			return memberId;
		}
		public void setMemberId(String memberId) {
			this.memberId = memberId;
		}
		public String getMembershipType() {
			return membershipType;
		}
		public void setMembershipType(String membershipType) {
			this.membershipType = membershipType;
		}
		public String getStartDate() {
			return startDate;
		}
		public void setStartDate(String startDate) {
			this.startDate = startDate;
		}
		public String getEndDate() {
			return endDate;
		}
		public void setEndDate(String endDate) {
			this.endDate = endDate;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
	    
}
