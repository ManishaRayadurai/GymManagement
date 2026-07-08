package com.gym.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import com.gym.bean.Member;
import com.gym.bean.Membership;
import com.gym.util.DBUtil;
import java.sql.ResultSet;
public class MemberDAO {
	public boolean addMember(Member member) {
		boolean flag= false;
		try {
			Connection con =DBUtil.getConnection();
			String query="insert into MEMBER_TBL values(?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,member.getMemberID());
			ps.setString(2,member.getFullName());
			ps.setString(3,member.getDob());
			ps.setString(4,member.getPhone());
			ps.setString(5,member.getEmail());
			ps.setString(6,member.getStatus());
			int rows =ps.executeUpdate();
			if (rows>0) {
				flag=true;
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return flag;
	}
	public Member findMember(String memberID) {
		Member member=null;
		try {
			Connection con=DBUtil.getConnection();
			String query="Select * from MEMBER_TBL where memberID=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,memberID);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				member=new Member(
						rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6) 
						);
			}
			con.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return member;
	}
	public boolean deleteMember(String memberID) {
		boolean flag=true;
		try {
			Connection con=null;
			String query="delete from MEMBER_TBL where memberID=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, memberID);
			int rows=ps.executeUpdate();
			if(rows > 0) {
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
