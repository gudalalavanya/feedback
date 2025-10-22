package fsdproject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    private static final String PASSWORD_PATTERN = "[0-9A-Za-z@]{6,}";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Display login form
        out.println("<html><head><title>Admin Login</title></head><body style='text-align:center; margin-top:50px;'>");
        out.println("<h2>Admin Login</h2>");
        out.println("<form action='AdminLoginServlet' method='post'>");
        out.println("Username: <input type='text' name='username' required><br><br>");
        out.println("Password: <input type='password' name='password' required><br><br>");
        out.println("<input type='submit' value='Login'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String roll_no = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            // 1. Validate password format
            if (!Pattern.matches(PASSWORD_PATTERN, password)) {
                out.println("<h2 style='color:red;text-align:center;'>"
                        + "Invalid Password Format. Must be at least 6 characters: letters, digits, or @</h2>");
                return;
            }

            // 2. Connect to database
            Class.forName("oracle.jdbc.driver.OracleDriver");
            try (Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "manager");
                 PreparedStatement pstmt = con.prepareStatement("SELECT * FROM admin WHERE roll_no = ?")) {

                pstmt.setString(1, roll_no);

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        // OPTIONAL: You can check password from DB here if stored

                        // 3. Login successful, create session
                        HttpSession session = request.getSession();
                        session.setAttribute("admin", roll_no);
                        session.setMaxInactiveInterval(600); // 10 minutes

                        // 4. Redirect to admin feedback page (make sure this servlet exists)
                        response.sendRedirect("AdminFeedbackServlet");
                    } else {
                        out.println("<h2 style='color:red;text-align:center;'>Invalid Admin Roll Number</h2>");
                        out.println("<a href='AdminLoginServlet'>Try Again</a>");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2 style='color:red;text-align:center;'>Error: " + e.getMessage() + "</h2>");
        }
    }
}
