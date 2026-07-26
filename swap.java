import java.util.Scanner;
public class swap{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("a :");
        int a = sc.nextInt();

        System.out.println("b :");
        int b = sc.nextInt();
        
        int temp = a;
        a = b;
        b = temp ;

        System.out.println("your swapped no is .....");

        System.out.println("a :" +a);
        System.out.println("b :" +b);
        sc.close();


    }
}