package com.example.demo.dao;

import com.example.demo.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PurchaseRequestDAO {

    public void getRequest(String status){

         String  sql = "SELECT * FROM purchase_request WHERE status =?" ;

         try {
             Connection con = DBConnection.getConnection();

             PreparedStatement ps = con.prepareStatement(sql);

             ps.setString(1,status);
             ResultSet rs = ps.executeQuery();

             while(rs.next()){
                 System.out.printf("%d %s %d %.2f %s %s %s %s%n",
                         rs.getInt("request_id"),
                         rs.getString("item_name"),
                         rs.getInt("quantity"),
                         rs.getDouble("price"),
                         rs.getString("requester_name"),
                         rs.getString("status"),
                         rs.getString("approver_name"),
                         rs.getDate("approval_date")
                 );
             }

             rs.close();
             ps.close();
             con.close();
         }
         catch (Exception e){
             e.printStackTrace();
         }
    }


    public void updateRequest(int requestId, String approverName, String status){

        String sql =  "UPDATE purchase_request SET status=?, approver_name=?, approval_date=CURDATE() WHERE request_id=?";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setString(2, approverName);
            ps.setInt(3, requestId);

            int rows = ps.executeUpdate() ;

            if(rows > 0){
                System.out.println("Request  Updated Successfully");
            }
            else{
                System.out.println("not update");
            }

         ps.close();
         con.close();
        }
        catch (Exception e){
             e.printStackTrace();
        }
     }


}
