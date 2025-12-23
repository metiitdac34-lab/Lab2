package patients;


public class InHousePatient extends Patient {
    
    private float discount;
    public InHousePatient(int pId,String pName,int bedType,int noOfDays,float discount)
    {
        super(pId,pName,bedType,noOfDays);
        this.discount=discount;

    }

    public InHousePatient() {
        super(0, null, 0, 0);
    }

    @Override
    public double  getBillAmount()
    {
        double amount=super.getBillAmount();
        double disamt=0;

        if(amount>5000)
        {
            discount = discount/100;
            disamt=amount * discount;
        }
        return disamt;
    }


}
