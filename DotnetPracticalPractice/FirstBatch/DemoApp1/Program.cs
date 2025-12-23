using System.IO.Pipes;
using Unemployment;
using System.Collections.Generic;
public class Program
{
    public static void Main(string[] args)
    {


        string name = args[0];
        string address = args[1];
        int choice = int.Parse(args[2]);
        List<FulltimeStaff> StaffMembF = new List<FulltimeStaff>();
        List<PartTimeStaff> StaffMembP = new List<PartTimeStaff>();

        if (choice == 1)
        {
            string dept = args[3];
            double salary = double.Parse(args[4]);
            FulltimeStaff staffmemberF = new FulltimeStaff(name, address, dept, salary);
            StaffMembF.Add(staffmemberF);

        }
        else
        {
            double hour = double.Parse(args[3]);
            double rate = double.Parse(args[4]);
            PartTimeStaff staffmemberP = new PartTimeStaff(name, address, hour, rate);
            StaffMembP.Add(staffmemberP);
        }

        foreach (var staff in StaffMembF)
        {
            staff.Display();

        }

        foreach (var staff in StaffMembP)
        {
            staff.Display();

        }






    }
}