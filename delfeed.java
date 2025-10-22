package fsdproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
public class delfeed {
	public static void main(String arg[])
	{
		try
		{
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("driver loaded successfully");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","manager");
		Statement s=con.createStatement();
		
		String query ="drop table  feed";
		PreparedStatement pstmt =con.prepareStatement(query);
		pstmt.executeUpdate();
		con.close();
		}
		catch(Exception e)
		{
			
		 System.out.println(e);
		}
}
}