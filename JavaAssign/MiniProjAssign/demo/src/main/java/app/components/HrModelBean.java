package app.components;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class HrModelBean {
    private String id;
    
    public final String  getId(){
        return id;
    }

    public boolean authenticate(String hrId, String password){
        try(var con = CompanyDB.pool.getConnection()){
            var stmt = con.prepareStatement("select count(userid) from hr_log where userid=? and password=?");
            stmt.setString(1, hrId);
            stmt.setString(2, password);
            var rs = stmt.executeQuery();
            rs.next();
            int count = rs.getInt(1);
            rs.close();
            stmt.close();
            if(count == 1){
                id = hrId;
                return true;
            }
            id = null;
            return false;
        }
        catch(SQLException e){
           throw new RuntimeException();
        }
        
    }


    public List<DeptEntity> getDept(){
         try(var con = CompanyDB.pool.getConnection()){
            var dept = new ArrayList<DeptEntity>();
            String sql = "select deptno,dname,loc from Dept";
            Statement stmt = con.createStatement();
            var rs = stmt.executeQuery(sql);
            while(rs.next()){
                var d = new DeptEntity(rs);
                dept.add(d);
            }
            rs.close();
            stmt.close();
            return dept;
         }
         catch(SQLException e){
            throw new RuntimeException();
         }
    }
}
