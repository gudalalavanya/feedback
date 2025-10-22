package fsdproject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AdminFeedbackServlet")
public class AdminFeedbackServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        String contextPath = request.getContextPath();

        try (PrintWriter out = response.getWriter()) {
            HttpSession session = request.getSession(false);

            if (session == null || session.getAttribute("admin") == null) {
                out.println("<html><head><title>Session Expired</title>");
                out.println("<style>");
                out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; text-align:center; background: #f8f9fa; padding:50px; }");
                out.println(".back-button { background-color: #4CAF50; color: white; border: none; padding: 12px 20px; border-radius: 6px; font-size: 16px; cursor: pointer; transition: background-color 0.3s ease; }");
                out.println(".back-button:hover { background-color: #45a049; }");
                out.println("</style>");
                out.println("</head><body>");
                out.println("<h2 style='color:red;'>Session expired or not logged in!</h2>");
                out.println("<button class='back-button' onclick='history.back()'>Back</button>");
                out.println("</body></html>");
                return;
            }

            out.println("<html><head><title>Admin Feedback</title>");
            out.println("<style>");
            out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; text-align:center; background: #f8f9fa; padding: 20px; }");
            out.println("table { border-collapse: collapse; margin:auto; width:90%; max-width:1000px; background:#fff; box-shadow:0 4px 8px rgba(0,0,0,0.1); }");
            out.println("th, td { border:1px solid #ddd; padding:12px 15px; }");
            out.println("th { background-color:#4CAF50; color:white; }");
            out.println("tr:nth-child(even) { background-color:#f2f2f2; }");
            out.println("tr:hover { background-color:#e9f5e9; }");
            out.println(".back-button { background-color:#4CAF50; color:white; border:none; padding:12px 20px; border-radius:6px; font-size:16px; cursor:pointer; transition: background-color 0.3s ease; }");
            out.println(".back-button:hover { background-color:#45a049; }");
            out.println("</style>");
            out.println("</head><body>");

            out.println("<h2>Submitted Feedback</h2>");
            out.println("<table>");
            out.println("<tr><th>Roll No</th><th>Name</th><th>Course</th><th>DMDW</th><th>CN</th><th>FLAT</th><th>SET_SUB</th><th>AI</th></tr>");

            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:xe", "system", "manager");

                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM feed ORDER BY roll_no");

                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>" + rs.getString("roll_no") + "</td>");
                    out.println("<td>" + rs.getString("name") + "</td>");
                    out.println("<td>" + rs.getString("course") + "</td>");
                    out.println("<td>" + rs.getString("DMDW") + "</td>");
                    out.println("<td>" + rs.getString("CN") + "</td>");
                    out.println("<td>" + rs.getString("FLAT") + "</td>");
                    out.println("<td>" + rs.getString("SET_SUB") + "</td>");
                    out.println("<td>" + rs.getString("AI") + "</td>");
                    out.println("</tr>");
                }
                con.close();

            } catch (Exception e) {
                e.printStackTrace();
                out.println("<tr><td colspan='8'>Error: " + e.getMessage() + "</td></tr>");
            }

            out.println("</table><br>");

            // Back button (JavaScript history back)
            out.println("<button class='back-button' onclick='history.back()'>Back</button>");

            out.println("</body></html>");
        }
    }
}
