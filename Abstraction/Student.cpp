#include <cstdio>
class area
{
  public:

  area()
  {
    lenght=20;
    breadth=40;
  }

  int area1()
  {
    return lenght*breadth;
  }
  
  void change(int w,int b)
  { 
    lenght=w;
    breadth=b;
    printf("%d%d",lenght,breadth);
  }

  void add()
  {
  int add=lenght+breadth;
  printf("the addition is%d\n",add);
  }

  private:
  int lenght;
  int breadth;

};

int main(void)
{
  area a1;
  printf("the area of reactangle is:%d\n",a1.area1());
  a1.change(10,10);
  printf("the area of reactangle is:%d\n",a1.area1());
  a1.add();
}