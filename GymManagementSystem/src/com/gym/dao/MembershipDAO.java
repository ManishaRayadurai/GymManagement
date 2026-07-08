package com.gym.dao;
import  com.gym.bean.Membership;
import java.sql.Connection;
import com.gym.util.DBUtil;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
public class MembershipDAO {
	public boolean enrollMembership(Membership membership) {
		boolean flag=true;
		try {
			Connection con=DBUtil.getConnection();
			String query="insert into MEMBERSHIP_TBL(?,?,?,?,?,?)";
			PreparedStatement ps =con.prepareStatement(query);
			ps.setInt(1,membership.getMembershipId());
			ps.setString(2,membership.getMemberId());
			ps.setString(3,membership.getMembershipType());
			ps.setString(4,membership.getStartDate());
			ps.setString(5,membership.getEndDate());
			ps.setString(6,membership.getStatus());
			int rows=ps.executeUpdate();
			if(rows>0) {
				flag=true;
			}
			con.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return flag;
	}
	public boolean cancelMembership(int membershipId) {
		boolean flag=true;
		try {
			Connection con=DBUtil.getConnection();
			String query="Update MEMBERSHIP_TBL set status= cancelled where membershipId=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1,membershipId);
			int rows=ps.executeUpdate();
			if(rows>0) {
				flag=true;
			}
			con.close();
		}
		catch(Exception e){
			System.out.println(e);
		}
		return flag;
		
	}
}
