import java.util.Scanner;
public class ternery{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter your age :");
        int age = sc.nextInt();
// syntax
        String result = (age >=18)? "eligible for vote": "not eligible for vote";
        System.out.println(result);
        sc.close();

    }
}