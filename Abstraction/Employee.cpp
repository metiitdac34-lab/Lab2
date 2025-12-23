#include <cstdio>

class Employee
{
  protected:
    int id;
    double salary;
    double comm;

    static int count; 


  public:
    // Employee()
    // {

    //     salary = 10000;
    //     comm = 5000;
    //     id=100+(++count);
    //     printf("Employee instance created\n");
    // }
     Employee(double ss,double cc)
     {
        salary = ss;
        comm = cc;
        id=100+(++count);
        printf("Employee instance created\n");
        


     }
     Employee(const Employee& other)
     {
      this->salary = other.salary;
      this->comm = other.comm;
      id = 100+(++count);
     }
     
  
     void PrintEmployee() const
     {
          
        printf("The emp id is=%d\n",id);
        printf("The emp salary is=%.2f\n",salary);
        printf("The emp comm is=%.2f\n",comm);
      
        // printf("The annual salary is:%lf",AnnualSalary());

    }
    double AnnualSalary() const
    {
       return (salary + comm)*12;

    }
    static int getCount(){
        return count;
    }

    virtual ~Employee()
    {
        count--;
        printf("Employee instance removed\n");
    }


};



class salesPerson:public Employee
{
    public:
      salesPerson(float ss,float cc,double b):Employee(ss,cc),bonus(b)
      {}

     double AnnualSalary()const
      {
        double asal=Employee::AnnualSalary() + bonus;
        return  asal;
      }

      void PrintSalesPerson() const{
        Employee::PrintEmployee();
        printf("The bonus of employee is :  %lf\n", bonus);
      }
    private:
      float bonus;
  

};

int Employee::count=0;

double Tax(const Employee& e)
{
  double asal = e.AnnualSalary();
  double tax = (asal > 200000) ? (asal - 200000) *0.20 : 0;
  return tax;
}





int main(void)
{
   
   Employee e1(20000,10000);
   
   e1.PrintEmployee();
   printf(" Annual sal : %lf\n",    e1.AnnualSalary());
   printf("--------------------------\n");
  // printf("The total count of employees are : %d\n" ,   Employee::getCount());
   printf("The tax of the employee is  : %lf\n" , Tax(e1));

   salesPerson e2(20000,1000,20000);
   e2.PrintEmployee();
   printf(" Annual sal : %lf\n",    e2.AnnualSalary());
   printf("--------------------------\n");
  // printf("The total count of employees are : %d\n" ,   Employee::getCount());

   printf("The tax of the employee is  : %lf\n" , Tax(e2));
   
  
}

