import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {

    // POST METHOD

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Step 1: Get existing session

        HttpSession session = request.getSession(false);

        if (session == null) {

            out.println("<h2>Session expired! Please register again.</h2>");

            out.println("<a href='step1.html'>Go Back</a>");

            return;
        }

        // Step 2: Read ratings

        String career = request.getParameter("career");

        String networking = request.getParameter("networking");

        String mentoring = request.getParameter("mentoring");

        // Step 3: Store ratings in session

        session.setAttribute("career", career);

        session.setAttribute("networking", networking);

        session.setAttribute("mentoring", mentoring);

        // Step 4: Retrieve alumni details

        String name = (String) session.getAttribute("name");

        String company = (String) session.getAttribute("company");

        // Step 5: Display result

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Alumni Review</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#e8eef5;}");

        out.println("table{border-collapse:collapse;width:70%;margin:auto;}");

        out.println("th,td{border:1px solid black;padding:12px;}");

        out.println("th{background:#cbdbea;}");

        out.println("h2{text-align:center;color:darkblue;}");

        out.println("footer{text-align:center;margin-top:25px;}");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<h2>Alumni Feedback Details</h2>");

        out.println("<table>");

        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Alumni Name</td><td>" + name + "</td></tr>");

        out.println("<tr><td>Company Name</td><td>" + company + "</td></tr>");

        out.println("<tr><td>Career Guidance</td><td>" + career + "</td></tr>");

        out.println("<tr><td>Networking Support</td><td>" + networking + "</td></tr>");

        out.println("<tr><td>Mentoring Quality</td><td>" + mentoring + "</td></tr>");

        out.println("</table>");

        // Step 6: Display session ID

        out.println("<footer>");

        out.println("<br>Session ID: " + session.getId());

        out.println("<br>Register Number: 721225ITDA17");

        out.println("<br>Server Time: " + new Date());

        out.println("<br><br>");

        out.println("<a href='ReviewServlet'>Logout</a>");

        out.println("</footer>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }


    // GET METHOD - LOGOUT

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        // Step 1: Get existing session

        HttpSession session = request.getSession(false);

        // Step 2: Invalidate session

        if (session != null) {

            session.invalidate();
        }

        // Step 3: Display logout message

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");

        out.println("<head><title>Logout</title></head>");

        out.println("<body style='text-align:center;font-family:Arial;'>");

        out.println("<h2>You have logged out!</h2>");

        out.println("<a href='step1.html'>Go Back to Registration</a>");

        out.println("</body>");

        out.println("</html>");

        out.close();
    }
}