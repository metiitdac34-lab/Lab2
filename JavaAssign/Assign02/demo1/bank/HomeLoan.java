package bank;

public class HomeLoan extends Loan {
    @Override
    public double getRate() {
        if(super.getPrinciple() > 2000000){
            return 0.11;
        }
       return  0.1;
    }
    
}
