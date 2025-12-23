namespace Unemployment;

public abstract class Staff
{
    public Staff(string n, string a)
    {
        Name = n;
        Address = a;        
    }
    public string Name
    {
        get;
        set;
    }

    public string Address
    {
        get;
        set;
    }

    public abstract void Display();

}