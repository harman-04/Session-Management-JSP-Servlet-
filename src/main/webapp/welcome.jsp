<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

    <html>
        <head>
            <meta http-equiv="Content-Type" content ="text/html; charset=ISO-8859-1">
            <title>Welcome Page</title>
        </head>

        <body>
            <form action = "logout" method="get" >

            <h2>
                Hello
                <%=request.getParameter("name")%>!
            </h2>

            <h3>Welcome to Home Page</h3>
            <br> <input type="submit" value="Logout"/>
          </form>
        </body>
   </html>