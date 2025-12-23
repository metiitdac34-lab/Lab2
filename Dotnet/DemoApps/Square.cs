namespace Geometry
{

   public class Square : Shape
    {
        public double Side { set; get; }
        public override double Area()
        {
            return Side * Side;
        }
    }
}