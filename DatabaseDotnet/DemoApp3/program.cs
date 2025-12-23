using  DemoApp.Data;
using Microsoft.EntityFrameworkCore;



using var shop = new CompanyDbcontext();
if(args.Length == 0)
{
    foreach(var entry in shop.Depts)
        Console.WriteLine("{0, -8}{1, 12:0.00}", entry.Id, entry.Loc);
}
else
{
    var Dept = shop.Depts
        .Include(e => e.Employees) //eager loading of child entities
        .Where(e => e.Id == args[0])
        .FirstOrDefault();
    if(Dept is not null)
    {
        foreach(var entry in Dept.Employees)
           Console.WriteLine("{0}\t{1}\t{2}", entry.empno, entry.ename, entry.sal);
    }
    else
        Console.WriteLine("No such Employee!");
}