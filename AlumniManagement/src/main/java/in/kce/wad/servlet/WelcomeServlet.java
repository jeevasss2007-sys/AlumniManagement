package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/AlumniWelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
     // Logout functionality
        if ("true".equals(request.getParameter("logout"))) {

            if (session != null) {
                session.invalidate();
            }

            response.sendRedirect("login.html");
            return;
        }

        // Check whether the user is logged in
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        // Get logged-in username
        String username = (String) session.getAttribute("username");

        // Retrieve all alumni
        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Alumni Welcome Page</title>");

        out.println("<style>");
        out.println("body{font-family:Arial;background:#e8eef5;margin:0;padding:20px;}");
        out.println(".container{width:85%;margin:30px auto;background:white;padding:25px;border-radius:10px;}");
        out.println("h2{text-align:center;color:darkblue;}");
        out.println("table{width:100%;border-collapse:collapse;margin-top:20px;}");
        out.println("th,td{border:1px solid #ccc;padding:12px;text-align:center;}");
        out.println("th{background:darkblue;color:white;}");
        out.println("tr:nth-child(even){background:#f2f2f2;}");
        out.println(".logout{display:inline-block;background:red;color:white;padding:10px 20px;text-decoration:none;border-radius:5px;}");
        out.println("footer{text-align:center;margin-top:30px;}");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h2>Welcome, " + escapeHtml(username) + "!</h2>");

        out.println("<h3>Registered Alumni Details</h3>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("<th>Created At</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");

            out.println("<td>" + escapeHtml(u.getUsername()) + "</td>");

            out.println("<td>" + escapeHtml(u.getEmail()) + "</td>");

            out.println("<td>" + escapeHtml(u.getCreatedAt()) + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><br>");

        out.println("<center>");
        out.println("<a class='logout' href='AlumniWelcomeServlet?logout=true'>Logout</a>");
        out.println("</center>");

        out.println("<footer>");
        out.println("<hr>");
        out.println("Register Number: 721225ITDA17");
        out.println("<br>Server Time: " + new Date());
        out.println("</footer>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }

    // Escape HTML characters before displaying user data
    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}