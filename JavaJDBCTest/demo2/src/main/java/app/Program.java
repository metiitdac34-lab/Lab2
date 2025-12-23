package app;

import java.sql.DriverManager;

public class Program{
    
    public static void main(String[] args) throws Exception{
        var con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdac" , "root" ,"root");
        int empId = Integer.parseInt(args[0]);
        String ename = args[1].toUpperCase();
        int deptno = Integer.parseInt(args[2]);
        double sal = Double.parseDouble(args[3]);
        double comm = Double.parseDouble(args[4]);
        con.setAutoCommit(false);
        try {
            var stmt = con.createStatement();
            stmt.executeUpdate("update employee set sal = sal+2000 where ename ='BLAKE'");
           stmt.close();
           
        } catch (Exception e) {
            // TODO: handle exception
        }

        


    }
}