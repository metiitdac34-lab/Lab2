using System;

delegate void AddString(string name);
class Program
{

    static  void PrintName(string s)
    {
        Console.WriteLine("Hello " + s);
    }
    static void Main(string[] args)
    {
        AddString s = PrintName;
        s("Pranav");
        
    }
}