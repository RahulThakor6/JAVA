import java.util.Scanner;
public class project2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===========MENU============");
        System.out.println("---------------------------");
        System.out.println("1. Calculator");
        System.out.println("2. Multiplication table");
        System.out.println("3. Area of circle ");
        System.out.println("4. Largest or smallest no ");
        System.out.println("5. Exit");
        int m = sc.nextInt();

        switch(m)
        {
            // calculator
        case 1:

        System.out.println("A =");
        Double a = sc.nextDouble();

        System.out.println("B =");
        Double b = sc.nextDouble();

        System.out.println("Addition :" +(a+b));
        System.out.println("subtraction :" +(a-b));
        System.out.println("Multiplication :" +(a*b));
        System.out.println("Division :" +(a/b));
        
                
                            break ;

                // mul table            
                            
           case 2:
            System.out.println("Table of :");
             int p = sc.nextInt();

              int q = 1;                 
    
        
        
        while (q <= 10) { 
            int mul = p * q ;
            System.out.println(p + " * " + q +" = " +mul); 
            
            if(mul == 49)
            {
                System.out.println(p + " * " + q +" = " +"RCB");
            }
            q++;

        } 
        break;

        // radious

        case 3:
             System.out.println("redious of circle : ");
        Double s = sc.nextDouble();

        Double area = 3.14 * s * s ;
        
        System.out.println("Area of circle : " +area);
        break ;

        // largest smallest
         
         case 4:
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

        // Exit

        case 5:
            System.out.println("menu is exited.......");
            break;
           
            default:
            System.out.println("Invalid Choice");
  
            
        }
        sc.close();
        }
        


    }
