import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Step 1: Set response type
        response.setContentType("text/html");

        // Step 2: Create PrintWriter
        PrintWriter out = response.getWriter();

        // Step 3: Read form values
        String name = request.getParameter("alumniName");

        String regno = request.getParameter("registerNo");

        String email = request.getParameter("email");

        String batch = request.getParameter("batch");

        String city = request.getParameter("city");

        String company = request.getParameter("companyDetails");

        // Step 4: Read checkbox values
        String[] mentoring =
                request.getParameterValues("mentoring");

        // Step 5: Join checkbox values
        String mentoringValue = "Not specified";

        if (mentoring != null && mentoring.length > 0) {
            mentoringValue = String.join(", ", mentoring);
        }

        // Step 6: Handle empty values
        if (name == null || name.trim().isEmpty())
            name = "Not specified";

        if (regno == null || regno.trim().isEmpty())
            regno = "Not specified";

        if (email == null || email.trim().isEmpty())
            email = "Not specified";

        if (batch == null || batch.trim().isEmpty())
            batch = "Not specified";

        if (city == null || city.trim().isEmpty())
            city = "Not specified";

        if (company == null || company.trim().isEmpty())
            company = "Not specified";

        // Step 7: Display HTML response
        out.println("<html>");
        out.println("<head>");

        out.println("<title>Alumni Registration Details</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#e8eef5;}");

        out.println("table{border-collapse:collapse;width:70%;margin:auto;}");

        out.println("th,td{border:1px solid black;padding:12px;text-align:left;}");

        out.println("th{background:#cbdbea;}");

        out.println("h2{text-align:center;color:darkblue;}");

        out.println("footer{text-align:center;margin-top:25px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h2>Alumni Registration Successful</h2>");

        out.println("<table>");

        out.println("<tr><th>Field</th><th>Value</th></tr>");

        out.println("<tr><td>Alumni Name</td><td>" + name + "</td></tr>");

        out.println("<tr><td>Register Number</td><td>" + regno + "</td></tr>");

        out.println("<tr><td>Email</td><td>" + email + "</td></tr>");

        out.println("<tr><td>Graduation Batch</td><td>" + batch + "</td></tr>");

        out.println("<tr><td>Current City</td><td>" + city + "</td></tr>");

        out.println("<tr><td>Mentoring Availability</td><td>" + mentoringValue + "</td></tr>");

        out.println("<tr><td>Company Details</td><td>" + company + "</td></tr>");

        out.println("</table>");

        // Step 8: Footer
        out.println("<footer>");

        out.println("<hr>");

        out.println("Register Number: 721225ITDA17");

        out.println("<br>Server Time: " + new Date());

        out.println("</footer>");

        out.println("</body>");

        out.println("</html>");

        out.close();
    }
}