package com.gym.app;

import java.util.Scanner;
import com.gym.service.GymService;
import com.gym.bean.Member;
import com.gym.bean.Membership;

public class GymMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GymService service = new GymService();

        System.out.println("---- GYM MANAGEMENT SYSTEM ----");
        System.out.println("1. Add Member");
        System.out.println("2. View Member");
        System.out.println("3. Remove Member");
        System.out.println("4. Enroll Membership");
        System.out.println("5. Cancel Membership");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {

        case 1:
            System.out.print("Enter Member ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            
            System.out.print("Enter Dob: ");
            String DateOfBirth = sc.nextLine();
            
            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            Member member = new Member(id, name,DateOfBirth,phone, email, "Active");

            boolean addResult = service.addNewMember(member);

            if(addResult)
                System.out.println("Member Added Successfully");
            else
                System.out.println("Failed to Add Member");

            break;

        case 2:
            System.out.print("Enter Member ID: ");
            String searchId = sc.nextLine();

            Member m = service.viewMember(searchId);

            if(m != null) {
                System.out.println("Member ID: " + m.getMemberID());
                System.out.println("Name: " + m.getFullName());
                System.out.println("Phone: " + m.getPhone());
                System.out.println("Email: " + m.getEmail());
                System.out.println("Status: " + m.getStatus());
            } else {
                System.out.println("Member Not Found");
            }

            break;

        case 3:
            System.out.print("Enter Member ID to Delete: ");
            String deleteId = sc.nextLine();

            boolean deleteResult = service.removeMember(deleteId);

            if(deleteResult)
                System.out.println("Member Deleted");
            else
                System.out.println("Delete Failed");

            break;

        case 4:
            Membership membership = new Membership(
                    80001,
                    "MB1001",
                    "Monthly",
                    "2025-01-01",
                    "2025-01-31",
                    "ACTIVE"
            );

            boolean enrollResult = service.enrollMembership(membership);

            if(enrollResult)
                System.out.println("Membership Enrolled");
            else
                System.out.println("Enrollment Failed");

            break;

        case 5:
            System.out.print("Enter Membership ID: ");
            int membershipId = sc.nextInt();

            boolean cancelResult = service.cancelMembership(membershipId);

            if(cancelResult)
                System.out.println("Membership Cancelled");
            else
                System.out.println("Cancel Failed");

            break;

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}