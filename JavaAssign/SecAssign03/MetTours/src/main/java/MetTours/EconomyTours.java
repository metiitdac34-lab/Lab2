package MetTours;
public class EconomyTours {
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
//parameterized
    public EconomyTours(int d, int person){
        days = d;
        noofPerson = person;
    }
//non parameterized 
    public EconomyTours(){
        this(5,10 );
    }

    public double getDaysRent(){
        int perday = 500;
        return noofPerson * perday * days;
        
    }

}

