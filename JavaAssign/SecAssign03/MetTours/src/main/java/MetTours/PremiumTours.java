package MetTours;

public class PremiumTours{

    private int days;
    private int noofPerson;

    public void setDays(int days){
        this.days = days;
    }
    public int getDays(){
        return days;
    }
    public void setPerson(int noofPerson){
        this.noofPerson = noofPerson;
    }
    public int getPerson(){
        return noofPerson;
    }

    public PremiumTours(int d, int person){
        days = d;
        noofPerson = person;
    }
//non parameterized 
    public PremiumTours(){
        this(5,10 );
    }

    @LuxuryTax(tax = 0.10)
    public double getDaysRentForCommon(){
       int baseamt = 1200;
       return baseamt * noofPerson * days ;
    }

    public double getDaysRentForWomen(){
        return getDaysRentForCommon()-200;
    }
     @LuxuryTax(tax = 0.09)
    public double getDaysRentForSeniors(){
        return getDaysRentForCommon() - 100;
    }
}
