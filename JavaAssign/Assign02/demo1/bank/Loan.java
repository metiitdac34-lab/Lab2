package bank;

public abstract  class Loan{
  private double principle;
  private int period;

  public double getPrinciple(){
     return principle;
  }

  
  public void setPrinciple(double principle){
    this.principle = principle;
 }

 
 public int getPeriod(){
    return period;
 }

 
 public void setPeriod(int period){
   this.period = period;
}

public abstract double getRate();

public double getEMI(){
    // double value = 1 + getRate() * period / 100;
    double emi = principle * (1+ getRate() * (period / 100.0)) / (12 * period);
    return emi;
}
}