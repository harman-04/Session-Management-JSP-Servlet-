import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/api")
public class SessionManagement extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the HttpSession object. If it doesn't exist, a new one will be created.
        HttpSession session = request.getSession();

        // Set a session attribute
        session.setAttribute("username", "Hitesh");

        // Retrieve the session attribute
        String username = (String) session.getAttribute("username");

        // Display the attribute value in the response
        response.getWriter().println("Username from Session: " + username);

        // Invalidate the session after displaying the attribute
        session.invalidate();
    }

}
