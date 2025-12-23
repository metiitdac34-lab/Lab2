using System.ComponentModel.DataAnnotations.Schema;

namespace DemoApp.Data;

[Table("dept")]
public class Dept
{
    [Column("deptno")]
    public string Id { get; set; }

    public string Dname { get; set; }

    public string Loc { get; set; } = [];

    public List<Employee> Employees { get; set; }
}
