using System;
using Payroll;


class Program
{

    public static void Main()
    {
        Banners b = new Banners();
        Banners b1 = new Banners(30, 40);

        CuveredBanner cv = new CuveredBanner(20, 20, 10);

        Console.WriteLine("The area of Banner b is {0}", b.Area());
        Console.WriteLine("The area of Banner b1 is {0:0.00}", b1.Area());
        Console.WriteLine("The area of Curved Banner cv is {0:0.00}", cv.Area());

    }
}