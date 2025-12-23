using DemoApp.Handler;

var builder = WebApplication.CreateBuilder(args);
var app = builder.Build();
app.MapGet("/Home", Greeting.Met);
app.MapGet("/Cdac", Greeting.Welcome);
app.MapPost("/Login", Greeting.Hello);
app.MapGet("/Bank", Greeting.Bank);
app.MapPost("/Calc", Greeting.Calc);

app.Run();