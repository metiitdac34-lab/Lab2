package app;

import app.tourism.data.DeptEntity;
import app.tourism.models.SiteModel;

public class Program {

    public static void main(String[] args) throws Exception {
        var site = new SiteModel();

        if (args.length == 0) {
            System.out.println("Enter params of what data you need.");
            return;
        }

        String command = args[0];

        switch (command) {
            case "dept":
                
                for (var e : site.getDept()) {
                    System.out.printf("%-16d %8s %10s%n",
                            e.getDeptno(),
                            e.getDname(),
                            e.getLocation());
                }
                break;

            case "emp":
                
                for (var e : site.getEmp()) {
                    System.out.printf("%-16s %8d %10.2f %10.2f%n",
                            e.getEname(),
                            e.getEmpno(),
                            e.getSal(),
                            e.getComm());
                }
                break;

            case "deptEmp":
           
                if (args.length < 2) {
                    System.out.println("Please provide a department number.");
                    return;
                }
                int deptNo = Integer.parseInt(args[1]);
                for (var e : site.getDeptEmp(deptNo)) {
                    System.out.printf("%-16s %8d %10.2f %10.2f%n",
                            e.getEname(),
                            e.getEmpno(),
                            e.getSal(),
                            e.getComm());
                }
                break;

            case "addEmp":
                
                if (args.length < 6) {
                    System.out.println("Usage: addEmp empno ename sal comm deptno");
                    return;
                }
                int empno = Integer.parseInt(args[1]);
                String ename = args[2];
                double sal = Double.parseDouble(args[3]);
                double comm = Double.parseDouble(args[4]);
                int deptno = Integer.parseInt(args[5]);

                DeptEntity dept = site.getDeptById(deptno);
                if (dept == null) {
                    System.out.println("Invalid department number: " + deptno);
                    return;
                }

                site.handleEmp(empno, ename, sal, comm, dept);
                System.out.println("Welcome " + ename);
                break;

            default:
                System.out.println("Unknown command: " + command);
                System.out.println("Available commands: dept, emp, deptEmp, addEmp");
                break;
        }
    }
}
