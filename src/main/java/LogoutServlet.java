import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public LogoutServlet() {
        super();
    }


    //doGet() method
    protected void doGet(HttpServletRequest request , HttpServletResponse response) throws ServletException , IOException {
        //Get the print writer object to write into the response
        PrintWriter out = response.getWriter();

        //Set the content type of response to "text/html"
        response.setContentType("text/html");

        //For understanding purpose, print the session object in the console before invalidation the session.
        IO.println("Session before invalidation: " + request.getSession(false));


        //Invalidate the session.
        request.getSession(false).invalidate();

        //Print the session object in the console after invalidating the session.
        IO.println("Session after invalidate: " + request.getSession(false));

        out.println("Thank you! You are successfully logged out.");

        out.close();
    }
}
