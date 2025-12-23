package app.components;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/emp")
public class EmployeeControllerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String deptnoParam = request.getParameter("deptno");
        if(deptnoParam != null){
            int deptno = Integer.parseInt(deptnoParam);
            DeptModelBean model = new DeptModelBean();
            model.setId(deptno);
            request.setAttribute("emp", model);  
        }

        request.getRequestDispatcher("/WEB-INF/pages/emp-view.jsp").forward(request, response);
    }
}
