import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
System.out.println("Enter your name :");
String name = sc.nextLine();
System.out.println("enter your age :");
int age = sc.nextInt();

System.out.println("Name :" +name);
System.out.println("Age :" +age);
sc.close();

}
}