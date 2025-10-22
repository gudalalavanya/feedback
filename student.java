package fsdproject;

import  java.sql.*;
public class student {
	public static void main(String[] args) {
		try
		{
		 Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","manager");
		if(con!=null)
		{
		 System.out.println("Connection Established");
		}
		String query="create table students(id int primary key,roll_no varchar(30) unique ,name varchar(40),course varchar(50))";
		PreparedStatement pstmt =con.prepareStatement(query);
			int res=pstmt.executeUpdate();
		}
		catch(Exception e)
		{
		System.out.println(e);
		}
		}

}