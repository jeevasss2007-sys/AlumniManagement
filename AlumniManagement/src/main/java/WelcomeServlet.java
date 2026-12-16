import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/WelcomeServlet")

public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        // Step 1: Set response type

        response.setContentType("text/html");

        // Step 2: Create PrintWriter

        PrintWriter out = response.getWriter();

        // Step 3: Read all cookies

        Cookie[] cookies = request.getCookies();

        String username = null;

        int visits = 0;

        // Step 4: Find username and visits cookies

        if (cookies != null) {

            for (Cookie c : cookies) {

                if (c.getName().equals("username")) {

                    username = c.getValue();

                }

                if (c.getName().equals("visits")) {

                    try {
                        visits = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        visits = 0;
                    }

                }
            }
        }

        // Step 5: Increase visit count

        visits++;

        // Step 6: Create or update visits cookie

        Cookie visitCookie =
                new Cookie("visits", String.valueOf(visits));

        visitCookie.setMaxAge(24 * 60 * 60);

        response.addCookie(visitCookie);

        // Step 7: Display HTML output

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Welcome Alumni</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#e8eef5;}");

        out.println(".container{width:450px;margin:50px auto;background:white;padding:25px;text-align:center;border-radius:10px;}");

        out.println("h2{color:darkblue;}");

        out.println("footer{margin-top:30px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        // Step 8: Display username

        if (username != null && !username.trim().isEmpty()) {

            out.println("<h2>Welcome back, " + username + "!</h2>");

        } else {

            out.println("<h2>Hello, Guest!</h2>");

        }

        // Step 9: Display visit count

        out.println("<p>You have visited this page "
                + visits + " times.</p>");

        out.println("<br>");

        out.println("<a href='WelcomeServlet'>Refresh Welcome Page</a>");

        out.println("<br><br>");

        out.println("<a href='name.html'>Enter Username</a>");

        // Step 10: Footer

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
}