namespace Payroll;

class Patient
{
    //private int patientId;
   
    //static int count=0;

        public Patient( int type, int day)
        {
            // patientId = ++count;
            Bedtype = type;
            Days = day;
        }

        public Patient():this(1,5){}
        public int Bedtype { get; set; }
        public int Days { get; set; }


    public virtual double  GetBillAmount()

    {
            return Days * GetPricePerDay();
    }

    public double GetPricePerDay()
    {
        
    if (Bedtype == 1)
        return 500;
        else if (Bedtype == 2)
        return 350;
        else
        return 200;
    }




}


 