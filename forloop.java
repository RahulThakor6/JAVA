import java.util.Scanner; 

public class forloop { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int a = sc.nextInt();

        for (int b=1; b<=a ; b++)
        {
            System.out.println(b);
        }
    }
} 