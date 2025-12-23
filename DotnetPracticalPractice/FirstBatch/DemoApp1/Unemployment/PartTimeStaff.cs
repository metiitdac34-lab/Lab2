namespace Unemployment;

    public class PartTimeStaff : Staff
    {
    public double NoOfHours { get; set; }
    public double RatePerHour { get; set; }
    public PartTimeStaff(string n, string a, double h, double r) : base(n, a)
    {
        NoOfHours = h;
        RatePerHour = r;
    }

    public override void Display()
    {
        Console.WriteLine($"The Details of Parttime  Staff is: name -{Name}, address -{Address}, Number of Hours -{NoOfHours}, Rate per Hour -{RatePerHour}");
    }
}

