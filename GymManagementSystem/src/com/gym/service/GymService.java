package com.gym.service;
 import com.gym.dao.*;
 import com.gym.bean.*;
public class GymService {
	MemberDAO memberdao=new MemberDAO();
	MembershipDAO membershipdao=new MembershipDAO();
	public boolean addNewMember(Member member) {
		if(member.getMemberID().isEmpty()) {
			System.out.println("Invalid ");
			return false;
		}
		return memberdao.addMember(member);
	}
	public Member viewMember(String memberId) {
		return memberdao.findMember(memberId);
	}
	public boolean removeMember(String memberId) {
		return memberdao.deleteMember(memberId);
	}
	public boolean enrollMembership(Membership membership) {
		return membershipdao.enrollMembership(membership);
	}
	public boolean cancelMembership(int membershipId) {
		return membershipdao.cancelMembership(membershipId);
	}
}
