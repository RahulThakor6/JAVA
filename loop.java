
import java.util.Scanner; 

public class loop { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        int a = 1; 
        System.out.println("Enter the number:"); 
        int b = sc.nextInt(); 
        
        while (a <= b) { 
            System.out.println(a); 
            a++; 
        } 
        
        sc.close(); 
    } 
}
