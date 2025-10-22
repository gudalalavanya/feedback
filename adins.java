package fsdproject;

import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class adins {
	public static void main(String[] args) {
		try
		{
		 Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","manager");
		if(con!=null)
		{
		 System.out.println("Connection Established");
		}
		String query="insert into admin(id,roll_no) values(?,?)";
		
		PreparedStatement pstmt =con.prepareStatement(query);
		Scanner n=new Scanner(System.in);
		System.out.println("enter the id:");
		int id= n.nextInt();
		System.out.println("enter the roll_no:");
		String roll_no=n.next();
     	
		pstmt.setInt(1,id);
		pstmt.setString(2,roll_no);
		
		int res=pstmt.executeUpdate();
		}
		catch(Exception e)
		{
		System.out.println(e);
		}
		}


}