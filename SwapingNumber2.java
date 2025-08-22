package swapingnumber2;


public class SwapingNumber2 
{

  
    public static void main(String[] args) 
    {
        int a = 5;
        int b = 6;//Q-3: Swap two variable without using third variable.
        
        a = a+b;
        b = a-b;
        a = a-b;
        
        System.out.println ("a = " +a);
        System.out.println("b = " +b);
    }
    
}
