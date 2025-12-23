namespace Payroll;

class CuveredBanner : Banners
{
    // private int radius;
    public int Radius { get; set; }
    public CuveredBanner(int w, int h, int r) : base(12,10)
    {
        Radius = r;
    }

    public override double Area()
    {
        return base.Area() - 0.86 * Radius * Radius;
    }
    
 
}
