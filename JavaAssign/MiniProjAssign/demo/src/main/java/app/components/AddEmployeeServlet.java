package app.components;


import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/add-employee")
public class AddEmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.getRequestDispatcher("/WEB-INF/pages/add-employee.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException{

        try {
            int empno = Integer.parseInt(request.getParameter("empno"));
            String ename = request.getParameter("ename");
            double sal = Double.parseDouble(request.getParameter("sal"));
            double comm = Double.parseDouble(request.getParameter("comm"));
            int deptno = Integer.parseInt(request.getParameter("deptno"));

            try(var con = CompanyDB.pool.getConnection()){
                con.setAutoCommit(true);
                var stmt = con.prepareStatement("INSERT INTO Employee(empno,ename,sal,comm,deptno) values(?,?,?,?,?)") ;
                stmt.setInt(1, empno);                                                                                                                                                                                                                
                stmt.setString(2, ename);
                stmt.setDouble(3, sal);
                stmt.setDouble(4, comm);
                stmt.setInt(5, deptno);

                int rs = stmt.executeUpdate();
                stmt.close();

                if(rs > 0){
                    response.sendRedirect("dept");
                }else{
                    request.setAttribute("problem", "Failed to add employee data");
                    request.getRequestDispatcher("/WEB-INF/pages/add-employee.jsp").forward(request, response);
                }

                
                
            }
            catch(NumberFormatException e){
                e.printStackTrace();
                request.getRequestDispatcher("/WEB-INF/pages/add-employee.jsp").forward(request, response);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
             request.getRequestDispatcher("/WEB-INF/pages/add-employee.jsp").forward(request, response);
        }
    }
}
