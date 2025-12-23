#include<stdio.h>

int main(){
    int choice;
    while(1)
     {
    
    printf("Choose male fenmale\n");
    scanf("%d", &choice);

    if(choice < 3){
       
        break;
    }
    printf("Incorrect gender pls enter again\n");
}

    int age = 0;
    printf("Enter ur age\n");
    scanf("%d",&age);

    switch(choice){
        case 1: 
             if(age > 21) printf("You are eligble\n");
             else printf("Not eligible\n");
             break;
        case 2: 
            if(age > 23) printf("You are eligble\n");
            else printf("Not eligible\n");
            break; 
        default: printf("Invalid gender choose again\n");
    }

    return 0;
}