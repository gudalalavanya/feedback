import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class studentlog extends HttpServlet {
   
    private static final String PASSWORD_PATTERN = "[0-9A-Za-z@]{6,}";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String rollNo = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            
            if (!Pattern.matches(PASSWORD_PATTERN, password)) {
                out.println("<h2 style='color:red;text-align:center;'>"
                          + "Invalid Password Format. Must be at least 6 characters: letters, digits, or @</h2>");
                return;
            }

            
            Class.forName("oracle.jdbc.driver.OracleDriver")
            
            ;

            
            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe", "system", "manager");

           
            String sql = "SELECT name, course FROM students WHERE roll_no = ?";
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, rollNo);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                
                String name = rs.getString("name");
                String course = rs.getString("course");

                
                HttpSession session = request.getSession();
                session.setAttribute("rollNo", rollNo);
                session.setAttribute("name", name);
                session.setAttribute("course", course);
                session.setMaxInactiveInterval(30);
               
                response.sendRedirect("feedback");

            } else {
               
                out.println("<h2 style='color:red;text-align:center;'>Invalid Roll Number</h2>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2 style='color:red;text-align:center;'>Error: " + e.getMessage() + "</h2>");
        }
    }
}