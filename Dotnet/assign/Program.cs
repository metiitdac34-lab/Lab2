using System;
using System.IO.Compression;
using Payroll;

class Program
{
    public static void Main()
    {
        Patient p1 = new Patient();

        Patient p2 = new Patient(1,12);
    
        InHousePatient ih = new InHousePatient(1, 12, 10);
    
        Console.WriteLine("the bill of p1 is:{0:0.00}", p1.GetBillAmount());
        Console.WriteLine("the bill of p2 is:{0:0.00}", p2.GetBillAmount());
        Console.WriteLine("the bill of Inhouse patient is:{0:0.00}", ih.GetBillAmount());






    }

  


}