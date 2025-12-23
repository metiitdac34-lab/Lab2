using Geometry;
class Program
{
    static void Main(string[] args)
    {
        Circle circle = new Circle();
        circle.Radius = 12;
        System.Console.WriteLine("The area of Circle is {0:0.0}", circle.Area());
        Square sq = new Square();
        sq.Side = 6;
        System.Console.WriteLine("The area of Square is {0:0.0}", sq.Area());
        Rectangle rect = new Rectangle();
        rect.Length = 6;
        rect.Breadth = 9;
        System.Console.WriteLine("The area of Rectangle is {0:0.0}", rect.Area());


    }
}