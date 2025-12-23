namespace Geometry
{
   public class Rectangle : Shape
    {
        public double Length { set; get; }
        public double Breadth { set; get; }
        public override double Area()
        {
            return Length * Breadth;
        }
    }
}