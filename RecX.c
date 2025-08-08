#include<stdio.h>

void Display(int No)   // callee
{
    static int iCnt = 0;
    
    if(iCnt < No)
    {
       printf("Jay Ganesh...\n");
       iCnt++;
       Display(No);   // Recursive call

    }
}
int main()   // Caller
{
    Display(3);
    print("End of main\n");
    return 0;
}