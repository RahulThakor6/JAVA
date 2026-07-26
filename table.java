 
import java.util.Scanner; 

public class table { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        System.out.println("Table of :");
        int a = sc.nextInt();

        int b = 1;
    
        
        
        while (b <= 10) { 
            int mul = a * b ;
            System.out.println(a + " * " + b +" = " +mul); 
            
            if(mul == 49)
            {
                System.out.println(a + " * " + b +" = " +"RCB");
            }
            b++;

        } 
        
        sc.close(); 
    } 
}
