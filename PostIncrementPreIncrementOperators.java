public class PostIncrementPreIncrementOperators 
{

    
    public static void main(String[] args) 
    {
       int x = 5, y, k;//Java Program to demonstrate Pre-increment and Post-increment Operators.
       y = x++;
       k = ++y; //Most Important.
       
       System.out.println(+x);
       System.out.println(+y);
       System.out.println(+k);
    }
    
}
