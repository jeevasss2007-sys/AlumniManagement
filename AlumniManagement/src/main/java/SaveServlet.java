import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SaveServlet")

public class SaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Step 1: Read username

        String username = request.getParameter("username");

        // Step 2: Create username cookie

        Cookie c = new Cookie("username", username);

        // Step 3: Set cookie lifetime (1 day)

        c.setMaxAge(24 * 60 * 60);

        // Step 4: Add cookie to response

        response.addCookie(c);

        // Step 5: Display output

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Username Saved</title>");
        out.println("</head>");

        out.println("<body style='text-align:center;font-family:Arial;'>");

        out.println("<h2>Username Saved Successfully!</h2>");

        out.println("<p>Welcome, " + username + "</p>");

        out.println("<a href='WelcomeServlet'>Welcome Page</a>");

        out.println("</body>");
        out.println("</html>");

        out.close();
    }
}