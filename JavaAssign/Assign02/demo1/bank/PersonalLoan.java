package bank;

public class PersonalLoan extends Loan {

    @Override
    public double getRate() {
        if(super.getPrinciple() > 500000){
            return 0.16;
        }
       return  0.15;
    }
    
}
