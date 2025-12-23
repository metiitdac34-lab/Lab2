namespace Payroll;

class Banners
{

    public int Width { get; set; }
    public int Height { get; set; }
    public Banners(int w, int h)
    {
        Width = w;
        Height = h;
        System.Console.WriteLine("Const 1 is called");
    }

    public Banners() : this(12, 10)
    {
    System.Console.WriteLine("Const 2 is called");
    }

    public virtual double Area()
    {
        return Width * Height;
    }













}