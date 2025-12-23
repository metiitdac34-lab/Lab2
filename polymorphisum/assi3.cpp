#include <cstdio>
#include <string>
using namespace std;
class patient
{    
    protected:
        string patientName;
        int bedType;
        int Days
        static int patientid;
    public:
        patient(string patientName="p1",string bedType="economic",int Days=10)
        {
            id=++id;
        }

    int getPricePerDay(int t)
        {
            if(t==1)
            {
                return 500;
            }
            else if(t==2)
            {
                return 350;
            }
            else
            {
                return 200;
            }

        }

    double getBillAmount()
        {
            double amount=Days*getPricePerDay();
            return amount;
        }   
};
patient::id=0;

class InHousePatient:public patient
{   private:
        float discount;
    public:

    InHousePatient(string pn,int bt,int d,float dis):patient(pn,bt,d),(dis)
    {
        int id=++id;
    }
    getBillAmount()
        {
            
        }

};