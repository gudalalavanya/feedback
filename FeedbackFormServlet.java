package fsdproject;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/feedback")
public class FeedbackFormServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("rollNo") == null) {
            response.sendRedirect("stulog.html");
            return;
        }

        String rollNo = (String) session.getAttribute("rollNo");
        String name   = (String) session.getAttribute("name");
        String course = (String) session.getAttribute("course");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Student Feedback Form</title>");

        // ✅ CSS styles added here
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f0f2f5; margin: 0; padding: 0; }");
        out.println(".container { max-width: 800px; margin: 40px auto; background: #ffffff; padding: 30px; box-shadow: 0 0 15px rgba(0,0,0,0.2); border-radius: 10px; }");
        out.println("h2 { text-align: center; color: #333333; margin-bottom: 30px; }");
        out.println(".student-info p { font-size: 16px; margin: 8px 0; }");
        out.println(".student-info label { font-weight: bold; color: #555555; margin-right: 5px; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
        out.println("th, td { padding: 12px; text-align: center; border: 1px solid #ddd; }");
        out.println("th { background-color: #4CAF50; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
        out.println("tr:hover { background-color: #f1f1f1; }");
        out.println("button[type='submit'] { background-color: #4CAF50; color: white; padding: 12px 25px; border: none; border-radius: 6px; font-size: 16px; cursor: pointer; }");
        out.println("button[type='submit']:hover { background-color: #45a049; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h2>Student Feedback Form</h2>");

        out.println("<div class='student-info'>");
        out.println("<p><label>Roll No:</label> " + rollNo + "</p>");
        out.println("<p><label>Name:</label> " + name + "</p>");
        out.println("<p><label>Course:</label> " + course + "</p>");
        out.println("</div>");

        out.println("<form action='SubmitFeedback' method='post'>");
        out.println("<table>");
        out.println("<tr><th>Subject</th><th>Excellent</th><th>Good</th><th>Satisfactory</th><th>Poor</th></tr>");

        String[] subjects = {"DMDW", "CN", "FLAT", "SET", "AI"};
        for (String sub : subjects) {
            out.println("<tr>");
            out.println("<td>" + sub + "</td>");
            out.println("<td><input type='radio' name='" + sub + "' value='Excellent' required></td>");
            out.println("<td><input type='radio' name='" + sub + "' value='Good'></td>");
            out.println("<td><input type='radio' name='" + sub + "' value='Satisfactory'></td>");
            out.println("<td><input type='radio' name='" + sub + "' value='Poor'></td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<br><div style='text-align:center;'>");
        out.println("<button type='submit'>Submit Feedback</button>");
        out.println("</div>");
        out.println("</form>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
