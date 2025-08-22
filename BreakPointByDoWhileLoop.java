public class BreakPointByDoWhileLoop 
{

    
    public static void main(String[] args) 
    {
        char i = 'a';
        
        do//Q-11:Print 'a' to 'z' and break in 'k' using do while loop.
        {
            System.out.print(i+ " ");
            
            if(i=='k')
            {
                break;
            }
            i++;
        }
        while(i<='z');
    }
    
}
