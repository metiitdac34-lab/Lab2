package app.components;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/inputs")
public class CalculateServlet extends HttpServlet{

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        String person = "Shubh";
        response.setContentType("text/html");
        response.getWriter().printf("""
                  <html>
                <head>
                    <title>demo-app</title>
                </head>
                <body>
                    <h1>Welcome %s</h1>
                   	<form method="post" action="/values">
			Principle: <input type="text"  name="principle">  
			Period: <input type="text"  name="time">  
			Rate: <input type="text"  name="rate">  
			<button type="submit">Submit</button>
		   </form> 
                </body>
            </html>
                
            
        
        """, person);

    }

   
    
}
