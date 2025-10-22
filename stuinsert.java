package fsdproject;


import java.sql.*;
import java.util.Scanner;
public class stuinsert {
	public static void main(String[] args) {
		try
		{
		 Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","manager");
		if(con!=null)
		{
		 System.out.println("Connection Established");
		}
		String query="insert into students(id,roll_no,name,course) values(?,?,?,?)";
		
		PreparedStatement pstmt =con.prepareStatement(query);
		Scanner n=new Scanner(System.in);
		System.out.println("enter the id:");
		int id= n.nextInt();
		System.out.println("enter the roll_no:");
		String roll_no=n.next();
     	System.out.println("enter the name:");
		String name=n.next();
		System.out.println("enter the course:");
		String course =n.next();
		pstmt.setInt(1,id);
		pstmt.setString(2,roll_no);
		pstmt.setString(3,name);
		pstmt.setString(4,course);
		int res=pstmt.executeUpdate();
		}
		catch(Exception e)
		{
		System.out.println(e);
		}
		}


}