package fsdproject;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class admin {
	public static void main(String[] args) {
		try
		{
		 Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","manager");
		if(con!=null)
		{
		 System.out.println("Connection Established");
		}
		String query="create table admin(id int primary key,roll_no varchar(30) unique )";
		PreparedStatement pstmt =con.prepareStatement(query);
			int res=pstmt.executeUpdate();
		}
		catch(Exception e)
		{
		System.out.println(e);
		}
		}

}