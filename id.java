import java.util.Scanner;
public class id{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Create your username :");
        String username = sc.nextLine();

        System.out.println("Create your New Password:");
        String password = sc.nextLine();

        System.out.println("account created successfully. ");

        System.out.println("------------LOGIN------------");
        System.out.println("USERNAME :-");
        String user = sc.nextLine();
         if (user.equals(username))
        {
           System.out.println("PASSWORD :-");
           String pass = sc.nextLine();
           if(pass.equals(password))
           {
             System.out.println("Username or Password is correct");
             System.out.println("......LOGIN SUCCESSFULLY......");
           }
            else
            {
                System.out.println("Password is wrong");
            }
               
        }
        else
        {
            System.out.println("Enter correct Username");
         
        }
        sc.close();
        
       

       
    }
}