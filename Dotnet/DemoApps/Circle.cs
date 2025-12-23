namespace Geometry
{

  public  class Circle : Shape
    {

        public double Radius { set; get; }
        public override double Area()
        {
            return 3.14 * Radius * Radius;
        }
    }
}