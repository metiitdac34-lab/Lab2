package patients;

public class Patient {
    private int pId;
    private String pName;
    private int bedType;
    private int noOfDays;

    public Patient(int pId,String pName,int bedType,int noOfDays)
    {
        this.pId=pId;
        this.pName=pName;
        this.bedType=bedType;
        this.noOfDays=noOfDays;
    }

    public double getBillAmount()
    {
        double amount=noOfDays*getPricePerDay();
        return amount;
    }
    public int getPricePerDay()
    {   
        if(bedType==1)
        {
            return 500;
        }
        else if(bedType==2)
        {
            return 350;
        }
        else if(bedType==3)
        {
            return 200;
        }
        else
        {System.out.println("Invalid Bed Type!!");}
        return 0;
    }

    
    
}
