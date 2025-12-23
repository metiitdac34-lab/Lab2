using Microsoft.EntityFrameworkCore;

namespace DemoApp.Data;

public class CompanyDbcontext: DbContext
{
    public DbSet<Dept> Depts { get; set; }

    public DbSet<Employee> employee { get; set; }
  protected override void OnConfiguring(DbContextOptionsBuilder optionsBuilder)
        {
            var connectionString = "Server=localhost;Database=cdac;User=root;Password=root;";
            var serverVersion = new MySqlServerVersion(new Version(8, 0, 30)); 

            optionsBuilder.UseMySql(connectionString, serverVersion);
        }
}