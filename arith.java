import java.util.Scanner;
public class arith{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("A =");
        Double a = sc.nextDouble();

        System.out.println("B =");
        Double b = sc.nextDouble();

        System.out.println("choose 1 for + :");
        System.out.println("choose 2 for - :");
        System.out.println("choose 3 for * :");
        System.out.println("choose 4 for / :");
        int choice = sc.nextInt();

        switch(choice) {
            case 1:
                System.out.println(a+b);
                break;
                case 2:
                    System.out.println(a-b);
                    break;
                    case 3:
                        System.out.println(a*b);
                        break;
                        case 4:
                            System.out.println(a/b);
                            break ;
            
        
        }
        sc.close();


    }
}