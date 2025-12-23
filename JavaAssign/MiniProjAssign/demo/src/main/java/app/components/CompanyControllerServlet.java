package app.components;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/")
public class CompanyControllerServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.getRequestDispatcher("/WEB-INF/pages/index-view.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request , HttpServletResponse response) throws ServletException, IOException{
        String userId = request.getParameter("userId");
        String password = request.getParameter("password");
        var model = new HrModelBean();
        if(model.authenticate(userId, password)){
            request.setAttribute(password, model);
            request.getRequestDispatcher("/WEB-INF/pages/dept-view.jsp").forward(request, response);
        }
        else{
            request.setAttribute("PROBLEM", "Invalid UserId or Password");
            request.getRequestDispatcher("/WEB-INF/pages/index-view.jsp").forward(request, response);
        }
    }

    
}
