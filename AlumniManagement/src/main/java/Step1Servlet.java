import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Step1Servlet")
public class Step1Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Step 1: Read form values

        String name = request.getParameter("alumniName");

        String company = request.getParameter("company");

        // Step 2: Create HTTP session

        HttpSession session = request.getSession();

        // Step 3: Store values in session

        session.setAttribute("name", name);

        session.setAttribute("company", company);

        // Step 4: Forward to rate.html

        RequestDispatcher rd =
                request.getRequestDispatcher("rate.html");

        rd.forward(request, response);
    }
}