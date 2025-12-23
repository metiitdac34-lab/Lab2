#include <cstdio>

    class Distance
    {
        private:
                int feet;
                int inches;

        public:

                Distance()
                {
                    feet=0;
                    inches=0;
                }

                Distance( int inch)
                {
                    feet=inch/12;
                    inches=inch%12;
                }

                Distance(int fe,int inch)
                {
                    feet=fe+inch/12;
                    inches=inch%12;
                }
                

                void Print()
                {
                    printf("feet:%d,inches=%d\n",feet,inches);
                }

                ~Distance()
                {
                    printf("Destructor has been called");


                }

    };

int main(void)
{
    Distance a;
    a.Print();
    Distance b(100);
    b.Print();
    Distance c(5,12);
    c.Print();

}