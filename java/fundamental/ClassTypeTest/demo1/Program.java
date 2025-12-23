class Program{

    public static void Advice(Investment inv)
    {
      inv.allowrisk(inv.TotalPayment()>50000);
    }

public static void main(String[] args) {
    System.out.println("welcome Invester");
    int n = Integer.parseInt(args[0]);
    int p= args.length > 1 ? Integer.parseInt(args[1])  : 5 ;
    Investment i =new Investment(n, p);
    System.out.println("The riskless future value is :" + i.futurevalue());
    i.allowrisk(true);
    System.out.println("The low risk future value is :" + i.futurevalue());
    Advice(i);
    System.out.println("The smart future value is :" + i.futurevalue());




}

}