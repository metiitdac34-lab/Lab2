using System;
using MySqlConnector;

class Program
{
    static void Main(string[] args)
    {
        try
        {
string connectionString = "Server=localhost;Database=cdac;User ID=root;Password=root;";
            using var connection = new MySqlConnection(connectionString);
            connection.Open();

            using var command = connection.CreateCommand();
            command.CommandText = "SELECT empno, ename, deptno, sal FROM employee";
            using var reader = command.ExecuteReader();
            while (reader.Read())
            {
                Console.WriteLine($"{reader.GetInt32(0)}\t{reader.GetString(1)}\t{reader.GetInt32(2)}\t{reader.GetInt32(3)}");
            }
        }
        catch (MySqlException ex)
        {
            Console.WriteLine($"MySQL Error: {ex.Message}");
        }
    }
}
