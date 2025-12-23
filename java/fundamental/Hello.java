import java.util.Scanner;

class Hello
{

void Investmest(double principle,int period)  //method declaration

{
    double c=(principle*period);
   System.out.println("The Future investment is:"+c);  
}


    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the Principle:");
        double principle=sc.nextDouble();
        System.out.println("Enter the period:");
        int period=sc.nextInt();
        
        Hello h1=new Hello();
        h1.Investmest(principle,period); //method invocation


        System.out.println("This is hello word program");
        sc.close();
    }
}