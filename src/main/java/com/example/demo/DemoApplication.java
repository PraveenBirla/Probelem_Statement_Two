package com.example.demo;

import com.example.demo.dao.PurchaseRequestDAO;
import com.example.demo.util.DBConnection;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Connection;
import java.util.Scanner;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PurchaseRequestDAO dao = new PurchaseRequestDAO();

        while(true){


            System.out.println("1. Display Pending Requests");
            System.out.println("2. Approve Request");
            System.out.println("3. Reject Request");
            System.out.println("4. Display Approved Requests");
            System.out.println("5. Display Rejected Requests");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){

                case 1:
                    dao.getRequest("Pending");
                    break;

                case 2:
                    System.out.print("Enter Request ID: ");
                    int approveId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Approver Name: ");
                    String approveName = sc.nextLine();

                    dao.updateRequest(approveId, approveName, "Approved");
                    break;

                case 3:
                    System.out.print("Enter Request ID: ");
                    int rejectId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Approver Name: ");
                    String rejectName = sc.nextLine();

                    dao.updateRequest(rejectId, rejectName, "Rejected");
                    break;

                case 4:
                    dao.getRequest("Approved");
                    break;

                case 5:
                    dao.getRequest("Rejected");
                    break;

                default:
                    System.out.println("Enter correct Input");
                    break;
            }
        }


    }

}
