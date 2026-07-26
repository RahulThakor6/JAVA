import java.util.Scanner;
public class terneryex{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks :");
        int m = sc.nextInt();

        String r = (m>=90)? "Grade A":
                   (m>=80)? "Grade B":
                   (m>=60)? "Grade C":
                   (m>=50)? "Grade D":
                   (m>=33)? "Grade E":
                            "Fail";
                            System.out.println(r);
       sc.close();                     

    }
}