namespace Unemployment;

public class FulltimeStaff : Staff
{

    public string Dept { get; set; }

    public double Salary { get; set; }
    public FulltimeStaff(string n, string a, string d, double s) : base( n,  a)
    {
        Dept = d;
        Salary = s;
    }

    public override void Display()
    {
        Console.WriteLine($"The Details of FullTime Staff is: name -{Name}, address -{Address}, Dept -{Dept}, Salary -{Salary}");
    }

}