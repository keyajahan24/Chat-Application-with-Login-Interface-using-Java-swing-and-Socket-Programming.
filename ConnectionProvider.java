/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package project;
import java.sql.*;


/**
 *
 * @author FAHIM
 */
public class ConnectionProvider {
    public static Connection getCon()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:MySQL://localhost:3306/java_user_database","root","");
            return con;
        }
        catch(Exception e)
        {
            return null;
        }
    }
  
   
    
}
