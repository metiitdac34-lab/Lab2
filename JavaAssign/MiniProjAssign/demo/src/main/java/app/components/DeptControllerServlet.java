package app.components;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dept")
public class DeptControllerServlet extends HttpServlet {
 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.getRequestDispatcher("/WEB-INF/pages/dept-view.jsp").forward(request, response);
    }

    @Override
   protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    int deptno = Integer.parseInt(request.getParameter("deptno"));
    var model = new DeptModelBean();

    request.setAttribute("deptno", deptno);
    request.setAttribute("model", model);

    request.getRequestDispatcher("/WEB-INF/pages/emp-view.jsp").forward(request, response);
}

    
}


