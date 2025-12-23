package app.components;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DeptEntity {
    
    private int deptno;
    private String dname;
    private String location;

    public DeptEntity(ResultSet source) throws SQLException{
        deptno = source.getInt("deptno");
        dname = source.getString("dname");
        location = source.getString("loc");
    }

    public int getDeptno() {
        return deptno;
    }
    public String getDname() {
        return dname;
    }
    public String getLocation() {
        return location;
    }
   
    
}
