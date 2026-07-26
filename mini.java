import java.util.Scanner;
public class mini {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2 to find redious.....");
        System.out.println("Enter 1 to find largest or smallest no ......");
        int choice = sc.nextInt();

        switch(choice)
        {
        
        case 1:
            
        System.out.println("enter no 1 :");
        int no1 = sc.nextInt();
        
        System.out.println("enter no 2 :");
        int no2 = sc.nextInt ();

        System.out.println("enter no 3 :");
        int no3 = sc.nextInt();

        if (no1>=no2 && no1>=no3)
        {
          System.out.println("largest no is :" +no1);
        }
          else if (no2>=no1 && no2>=no3)
          {
            System.out.println("largest no is :" +no2);
          }

          else if (no3>=no1 && no3>=no2){
            System.out.println("largest no is :" +no3);
          }

          // smallest no 

           if (no1<=no2 && no1<=no3)
        {
          System.out.println("smallest no is :" +no1);
        }
          else if (no2<=no1 && no2<=no3)
          {
            System.out.println("smallest no is :" +no2);
          }

          else if (no3<=no1 && no3<=no2){
            System.out.println("smallest no is :" +no3);
          }
        break;
        
         
         
        case 2:
        
             System.out.println("redious of circle : ");
        Double r = sc.nextDouble();

        Double area = 3.14 * r * r ;
        
        System.out.println("Area of circle : " +area);
        break;
        
         

        
    }
    }
}