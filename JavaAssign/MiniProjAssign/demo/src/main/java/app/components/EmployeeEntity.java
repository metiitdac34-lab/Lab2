package app.components;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeEntity {
    private int empno;
    private String ename;

    private double salary;
    private double commission;
    private int deptno;

     public EmployeeEntity(ResultSet source) throws SQLException
     {
        empno = source.getInt("empno");
        ename = source.getString("ename");
        // job = source.getString("job");
        salary = source.getDouble("sal");
        commission = source.getDouble("comm");
        deptno = source.getInt("deptno");

     }


    public int getEmpno() {
        return empno;
    }
    public void setEmpno(int empno) {
        this.empno = empno;
    }
    public String getEname() {
        return ename;
    }
    public void setEname(String ename) {
        this.ename = ename;
    }
    
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getCommission() {
        return commission;
    }
    public void setCommission(double commission) {
        this.commission = commission;
    }
    public int getDeptno() {
        return deptno;
    }
    public void setDeptno(int deptno) {
        this.deptno = deptno;
    }



}
