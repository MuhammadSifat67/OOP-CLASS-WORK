public class BreakPointByWhileLoop 
{

    
    public static void main(String[] args)
    {
        char i = 'a';//Q-10:Print 'a' to 'z' and break in 'k' using while loop.
        
        while (i<='z')
        {
            System.out.print(i+ " ");
            
            if (i=='k')
            {
                break;
            }
            i++;
        }
    }
    
}
