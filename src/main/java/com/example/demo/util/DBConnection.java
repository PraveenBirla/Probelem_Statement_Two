package com.example.demo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection {

   private  static String url = "jdbc:mysql://localhost:3306/purchase_system";
   private static  String USER = "praveen";
   private static   String PASSWORD = "praveen";

    public static Connection getConnection(){

        Connection con = null;

        try{
                 con = DriverManager.getConnection(url,USER,PASSWORD);
               System.out.println("Database Connected Successfully!");
        }
        catch (Exception e){
             e.printStackTrace();
        }
        return con;
    }
}
