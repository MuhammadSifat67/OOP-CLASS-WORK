package breakpointbyforloop;


public class BreakPointByForLoop 
{

    
    public static void main(String[] args) 
    {
        char i;//Q-9:Print 'a' to 'z' and break in 'o' using for loop.
        System.out.print("The Characters from 'a' to 'z' is: ");
       for(i = 'a'; i<='z'; i++)
       {
        System.out.print( i+ " ");
       if(i=='o')
        {
           break;
        }
       }
        
    }
    
}
