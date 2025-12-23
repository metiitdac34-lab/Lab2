namespace DemoApp.Data;

public class Employee
{
    //persistent property
    public string Id { get; set; }

    //persistent property
    public int Ename { get; set; }


    //navigation property (one-to-many relationship)
    public List<Dept> Deptno { get; set; } = [];
    public int Sal { get; set; }
    public int Comm { get; set; }
     
     
}