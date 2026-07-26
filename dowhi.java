import java.util.Scanner; 

public class dowhi { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 

        System.out.println("Enter the num :");
        int i = sc.nextInt();
        int a = 1;
        do
        {
            System.out.println(a);
            a++;
        }
        while(a<=i);
        sc.close();

    }
}