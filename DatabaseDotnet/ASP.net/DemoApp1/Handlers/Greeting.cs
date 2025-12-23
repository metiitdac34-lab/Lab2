namespace DemoApp.Handlers;

public class Greeting
{
    public static async Task Ticks(HttpResponse response)
    {
        await response.WriteAsync(Environment.TickCount.ToString());
    }

    public static async Task Welcome(HttpResponse response)
    {
        await response.WriteAsync($"""
        <html>
            <head>
                <title>DemoApp</title>
            </head>
            <body>
                <h1>Welcome Visitor</h1>
                <p>
                    <b>Current Time: </b>{DateTime.Now}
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
            name = "Idiot";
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
    
     public static async Task Hii(HttpRequest request, HttpResponse response)
    {
        string name = request.Form["person"];
        if(name.Length == 0)
            name = "heello!!";
        await response.WriteAsync($"""
        <html>
            <head>
                <title>DemoApp</title>
            </head>
            <body>
                <h1>Hii {name}</h1>
                <p>
                    <b>Your OTP: </b>{Random.Shared.Next(1000, 10000)}
                </p>
            </body>
        </html>
        """);
    }

}