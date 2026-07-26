import java.util.Scanner;
public class area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("redious of circle : ");
        Double r = sc.nextDouble();

        Double area = 3.14 * r * r ;
        
        System.out.println("Area of circle : " +area);
        sc.close();






    }
}