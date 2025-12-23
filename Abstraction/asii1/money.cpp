#include <cstdio>
 
class money 
{
    private:
        int ruppes;
        int paise;

    public:

        money()
        {
            ruppes=0;
            paise=0;
        }
        money(int rs)
        { 
            ruppes = rs;
            paise = 0;


        }

        money(int rs, int pai){
            ruppes = rs + (pai / 100);
            paise = pai % 100 ;  
            

        }

        void Print(){
            printf("The total money is : %d rupees and %d paise\n" , ruppes, paise);
        }


    money operator+(const money& other) const
    {
       
       return money(this->ruppes+other.ruppes,this->paise+other.paise);
    }
    money operator-(const money& other) const
    {
       
       return money(this->ruppes-other.ruppes,this->paise-other.paise);
    }



};


int main(void){
 
    money m1;
    money m2(20);
    money m3(44, 102400);
    m1.Print();
    m2.Print();
    m3.Print();

    money m4 = m3 + m2;

    money m5 = m4 - m2;
    m4.Print();
    m5.Print();


    return 0;
}