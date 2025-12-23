import bank.HomeLoan;
import bank.PersonalLoan;

public class Program {
    public static void main(String[] args) {
        HomeLoan hm = new HomeLoan();
        PersonalLoan pm = new PersonalLoan();
        hm.setPrinciple(600000);
        hm.setPeriod(12);
        pm.setPrinciple(2100000);
        pm.setPeriod(12);

        System.out.println("The emi for home loan is " + hm.getEMI());
        System.out.println("The emi for personal loan is " + pm.getEMI());
    }
}
