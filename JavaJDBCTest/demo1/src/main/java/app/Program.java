package app;

import java.sql.DriverManager;

public class Program{
    
    public static void main(String[] args) throws Exception{
        var con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdac" , "root" ,"root");
        var stmt = con.createStatement();

        if(args.length == 0){
            var rs = stmt.executeQuery("select empno,ename,deptno,sal,comm from Employee");
            while(rs.next()){
                System.out.printf("%d\t%s\t%d\t%.2f\t%.2f", rs.getInt(1), rs.getString(2) , rs.getInt(3),rs.getDouble(4),rs.getDouble(5));

            }
            rs.close();
        }else{
            int id = Integer.parseInt(args[0]);
            int n = stmt.executeUpdate("update Employee set sal= sal+1000 where empno = " + id);
            if(n==0){
                System.out.println("No such employee");
            }
            else{
                System.out.println("Employee data updated");
            }
            stmt.close();
            con.close();

        }

    }
}