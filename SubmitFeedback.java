package fsdproject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/SubmitFeedback")
public class SubmitFeedback extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            HttpSession session = request.getSession(false);

            // Shared CSS Styles
            String cssStyles = "<style>"
                    + "body { font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 0; padding: 0; }"
                    + ".container { max-width: 600px; margin: 50px auto; background-color: #fff; padding: 30px; box-shadow: 0 0 15px rgba(0,0,0,0.2); border-radius: 10px; text-align: center; }"
                    + "h2 { margin-bottom: 20px; }"
                    + ".success { color: green; }"
                    + ".error { color: red; }"
                    + ".back-button { background-color: #4CAF50; color: white; border: none; padding: 12px 25px; border-radius: 6px; font-size: 16px; cursor: pointer; transition: background-color 0.3s ease; }"
                    + ".back-button:hover { background-color: #45a049; }"
                    + "</style>";

            // Session validation
            if (session == null || session.getAttribute("rollNo") == null) {
                out.println("<html><head><title>Session Expired</title>" + cssStyles + "</head>");
                out.println("<body><div class='container'>");
                out.println("<h2 class='error'>Session expired! Please log in again.</h2>");
                out.println("<button class='back-button' onclick='history.go(-2)'>Back</button>");
                out.println("</div></body></html>");
                return;
            }

            // Get session attributes
            String rollNo = (String) session.getAttribute("rollNo");
            String name   = (String) session.getAttribute("name");
            String course = (String) session.getAttribute("course");

            // Get feedback values
            String dmdw   = request.getParameter("DMDW");
            String cn     = request.getParameter("CN");
            String flat   = request.getParameter("FLAT");
            String setsub = request.getParameter("SET");
            String ai     = request.getParameter("AI");

            Class.forName("oracle.jdbc.driver.OracleDriver");
            try (Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "system", "manager")) {

                // Check if feedback already submitted
                String checkSql = "SELECT COUNT(*) FROM feed WHERE roll_no = ?";
                try (PreparedStatement checkStmt = con.prepareStatement(checkSql)) {
                    checkStmt.setString(1, rollNo);
                    try (ResultSet rs = checkStmt.executeQuery()) {
                        if (rs.next() && rs.getInt(1) > 0) {
                            out.println("<html><head><title>Already Submitted</title>" + cssStyles + "</head>");
                            out.println("<body><div class='container'>");
                            out.println("<h2 class='error'>You have already submitted feedback!</h2>");
                            out.println("<button class='back-button' onclick='history.go(-2)'>Back</button>");
                            out.println("</div></body></html>");
                            return;
                        }
                    }
                }

                // Insert feedback
                String sql = "INSERT INTO feed(roll_no, name, course, DMDW, CN, FLAT, SET_SUB, AI) "
                           + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                    pstmt.setString(1, rollNo);
                    pstmt.setString(2, name);
                    pstmt.setString(3, course);
                    pstmt.setString(4, dmdw);
                    pstmt.setString(5, cn);
                    pstmt.setString(6, flat);
                    pstmt.setString(7, setsub);
                    pstmt.setString(8, ai);

                    int rows = pstmt.executeUpdate();

                    out.println("<html><head><title>Feedback Submitted</title>" + cssStyles + "</head>");
                    out.println("<body><div class='container'>");
                    if (rows > 0) {
                        out.println("<h2 class='success'>Thank you, " + name + "! Your feedback has been submitted successfully.</h2>");
                    } else {
                        out.println("<h2 class='error'>Error: Feedback could not be saved. Please try again.</h2>");
                    }
                    out.println("<button class='back-button' onclick='history.go(-2)'>Back</button>");
                    out.println("</div></body></html>");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            try (PrintWriter out = response.getWriter()) {
                String cssStyles = "<style>"
                        + "body { font-family: Arial, sans-serif; background-color: #f8d7da; margin: 0; padding: 0; }"
                        + ".container { max-width: 600px; margin: 50px auto; background-color: #fff; padding: 30px; box-shadow: 0 0 15px rgba(0,0,0,0.2); border-radius: 10px; text-align: center; }"
                        + ".error { color: red; }"
                        + ".back-button { background-color: #4CAF50; color: white; border: none; padding: 12px 25px; border-radius: 6px; font-size: 16px; cursor: pointer; transition: background-color 0.3s ease; }"
                        + ".back-button:hover { background-color: #45a049; }"
                        + "</style>";
                out.println("<html><head><title>Error</title>" + cssStyles + "</head>");
                out.println("<body><div class='container'>");
                out.println("<h2 class='error'>An unexpected error occurred. Please try again later.</h2>");
                out.println("<button class='back-button' onclick='history.go(-2)'>Back</button>");
                out.println("</div></body></html>");
            }
        }
    }
}
