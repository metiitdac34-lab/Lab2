#include<cstdio>


int add(int a,int b)
{
   return a+b;
}

int sub(int a,int b)
{
    return a-b;    
}

int common (int a,int b,int (*funct)(int,int))
{

return funct( a, b);

}


int main()
{

int a=20,b=10;
printf("The addition is :%d",common(a,b,&add));
printf("The addition is :%d",common(a,b,&sub));

}
