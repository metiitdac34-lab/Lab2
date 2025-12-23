public class Investment {
    private int installment;
    private int years;
    private RiskLevel.None;
    
public Investment(int inst,int yer)
{
   installment=inst;
   years=yer;
   risk=false;
}

public int TotalPayment()
  {
    return installment*years;
}

public void  allowrisk(boolean yes)
{
    risk=yes;
}
public double futurevalue()
{
    double i = risk ? 0.08 : 0.06;
    return (installment / i) * (Math.pow(1 + i, years) - 1);  
}
}