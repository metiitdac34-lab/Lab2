namespace DemoApp.Handler;

public class Greeting
{
    public static async Task Met(HttpResponse response)
    {
        await response.WriteAsync($"""
        <html>
        <head><title>Resume</title></head>
        <body>
        <h1>Shubham Chine</h1>
        <p>College : MET IIT Cdac Bandra</p>
        <p>Course : PG-DAC</p>
        <p>Location : Shirdi</p>
        </body>
        </html>
        """);
    }

    public static async Task Welcome(HttpRequest request, HttpResponse response)
    {
        await response.WriteAsync($"""
        <html>
            <head>
                <title>Form</title>
            </head>
            <body>
                <h1>Welcome Student</h1>
                <p>
                    <b>Course : PG-DAC</b>
                </p>
                <form action="Login" method="POST">
                    <b>Name: </b>
                    <input type="text" name="person"/>
                    <input type="submit" value="Greet"/>
                </form>
            </body>
        </html>
        """);
    }

    public static async Task Hello(HttpRequest request, HttpResponse response)
    {
        string name = request.Form["person"];
        if (name.Length == 0)
            name = "Guest";
        await response.WriteAsync($"""
        <html>
            <head>
                <title>DemoApp</title>
            </head>
            <body>
                <h1>Hello {name}</h1>
                <p>
                    <b>Your OTP: </b>{Random.Shared.Next(100000, 1000000)}
                </p>
            </body>
        </html>
        """);
    }

    public static async Task Bank(HttpRequest request, HttpResponse response)
    {
        await response.WriteAsync($"""
        <html>
            <head>
                <title>Form</title>
            </head>
            <body>
                <h1>Welcome to Chine bank</h1>
                <p>
                    <b>Course : PG-DAC</b>
                </p>
                <form action="/Calc" method="POST">
                    <p>Principle: </p>
                    <input type="text" name="principle"/>
                     <p>Period: </p>
                    <input type="text" name="period"/>
                     <p>Rate: </p>
                    <input type="text" name="rate"/>
                    <input type="submit" value="GetInterest"/>
                </form>
            </body>
        </html>
        """);
    }


    public static async Task Calc(HttpRequest request, HttpResponse response)
    {
         double amt = double.Parse(request.Form["principle"]);
          double period = double.Parse(request.Form["period"]);
           double rate = double.Parse(request.Form["rate"]);

        double value = amt * period * rate;
        double interest = value / 100;
       
        await response.WriteAsync($"""
        <html>
            <head>
                <title>Met Bank</title>
            </head>
            <body>
                <h1>Hello Customer </h1>
                <p>Your calculated interest is: {interest}</p>
               
            </body>
        </html>
        """);
    }

}