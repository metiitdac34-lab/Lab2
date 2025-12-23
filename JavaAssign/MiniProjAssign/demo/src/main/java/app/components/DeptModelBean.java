package app.components;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DeptModelBean {
    private int id;

    public  final int getId(){
        return id;
    }
     public void setId(int id) {
        this.id = id;
    }

    public List<EmployeeEntity> getEmployees(){
        try(var con = CompanyDB.pool.getConnection()){
           var emps = new ArrayList<EmployeeEntity>();
           var stmt = con.prepareStatement("select empno,ename,sal,comm,deptno from Employee where deptno = ?");
           stmt.setInt(1, id);
           var rs = stmt.executeQuery();

           while(rs.next()){
             var emp = new EmployeeEntity(rs);
             emps.add(emp);
           }
           rs.close();
           stmt.close();
           return emps;
        } 
        catch(SQLException e){
            throw new RuntimeException();
        }
        
    }


}
