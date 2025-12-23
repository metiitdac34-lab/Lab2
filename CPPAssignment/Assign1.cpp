
#include<cstdio>
#include<iostream>

class Loan{
public:
    Loan(int prince=0,float peri=0)
    {
            principle=prince;
            period=peri;

    }

    virtual float GetRate() const=0;  

   

  int getPrinciple()const
  {
    return principle;
  }

  void setPrinciple(int principle)
  {
     principle = principle;
  }

  float getPeriod()const
  {
    return period;
   
  }
    void setPeriod(float period)
  {
    period=period;
  }

  double GetEmi() const
{ 
    
    double emi = principle * (1+GetRate()*period/100)/(12*period);
    return emi;
}

  virtual~Loan(){}
 
protected:
   int principle;
   float period;
};

class PersonalLoan:public Loan
{
  public:

    PersonalLoan(int p , float per):Loan(p,per)
    {}

    float GetRate()const override
    {
        if(principle<500000)
        {
            float rate=15.0f/100;
            //return (principle*period*rate)/100;
            return rate;
        }
        else
        {
            float rate=16.0f/100;
            //return (principle*period*rate)/100; 
            return rate;
        }
    }

};

class HomeLoan:public Loan
{
  public:
    HomeLoan(int p, float per):Loan(p,per)
    {}

    float GetRate() const override
    {
        if(principle<2000000)
        {
            float rate=10.0f/100;
            //return (principle*period*rate)/100;
            return rate;
        }
        else
        {
           float rate=11.0f/100;
            //return (principle*period*rate)/100;
            return rate; 
        }
    }
};

int main(void)
{
   int principle;
   float period;
   printf("Enter the principle and period: \n");
   scanf("%d%f",&principle,&period);

    Loan* h=new HomeLoan(principle,period);
    Loan* p=new PersonalLoan(principle,period);

    
    printf("Your Home Emi is:%.2f\n",h->GetEmi());
    printf("Your personal Emi is:%.2f\n",p->GetEmi());

    delete h;
    delete p;


}


