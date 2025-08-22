public class SwapingNumber 
{

   
    public static void main(String[] args) 
    {
        int a = 5;
        int b = 6;//Q-2: Swap two variable using third variable.
        int swap;
        
        swap = a;
        a = b;
        b = swap;
        
        System.out.println ("a = " +a);
        System.out.println ("b = " +b);
    }
    
}
