package app.components;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/values")
public class GetValueServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException{
        double principle = Double.parseDouble(request.getParameter("principle"));
        double rate = Double.parseDouble(request.getParameter("rate"));
        int time = Integer.parseInt(request.getParameter("time")) ;

        double answer = principle * rate * time;
        answer = answer/100;
        response.getWriter().printf("""
                 <html>
                <head>
                    <title>demo-app</title>
                </head>
                <body>
                    <h1>Final Answer: %.2f</h1  
                </body>
            </html>
                """,answer);
    }
}
