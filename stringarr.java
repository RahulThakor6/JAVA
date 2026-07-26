import java.util.Scanner;
public class stringarr{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("how many students :");
        int a = sc.nextInt();
        sc.nextLine(); 
        
         String [] name = new String[a];
          System.out.println("enter the names :");
          
        for(int i = 0 ; i<name.length ; i++)
        {   
           
            name[i] = sc.nextLine();
            
        }
        System.out.println("stored the student name.....");
        System.out.println("Enter 1 for show student name ");
        System.out.println("Enter 2 for exit");
        int choice = sc.nextInt();

        switch(choice)
        {
            case 1:
                int i = 0;
                while( i <a )
                {
                System.out.println("student " + (i+1)+ " name is " +name[i]);
                i++;
                }
                break;
            case 2:
                System.out.println("exited successfully.....");  
                break;  
        }

       sc.close();
    }
}