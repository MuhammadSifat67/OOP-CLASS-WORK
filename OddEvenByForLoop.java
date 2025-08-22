public class OddEvenByForLoop 
{

    
    public static void main(String[] args) 
    {
        int i;//Q-6:Print 0ddEven from 1 to 10 using for loop.
        
        for(i=1; i<=10; i++)
        {
            if(i%2==0)
            {
                System.out.println("The Output is 'Even': " +i);
            }
            else if(i%2!=0)
            {
                System.out.println("The Output is 'Odd': " +i);
            }
            else
            {
                System.out.println("INVALID INPUT." +i);
            }
                
       }
    }
    
}
