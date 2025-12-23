#include <cstdio>
class Employee
{

 
private:

    double salary;
    double comm;
    int id;
    static int count; 


public:


    Employee()
    {
        salary=50000;
        comm=10000;
        id=100+(++count);
    }
    Employee(double sal,double cm)
    {
       salary=sal;
       comm=cm;
       id=100+(++count);
    }

    void PrintEmployee()
    {
            printf("%.2f",salary);
            printf("%.2f",comm);
            printf("%d",id);
    }
    



   
};
int Employee::count=0;










int main(void)
{
  
    Employee a;
    printf("Print the Employee data:\n");
    a.PrintEmployee();
    Employee b(50000,1000);
    printf("\nPrint the Employee data:\n");
    b.PrintEmployee();



}