import java.util.Scanner;
public class project3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

          System.out.println("Enter how many numbers you want to enter :");
                int num = sc.nextInt();
                 sc.nextLine();
                 int [] arr = new int[num];
                  System.out.println("Enter the numbers :");
                 for (int i = 0 ; i<arr.length ; i++)
                   {
                   arr [i] = sc.nextInt();
                    }
         System.out.println("==========MENU==========");
        System.out.println("1. show the numbers ");
        System.out.println("2. Sum of numbers");
        System.out.println("3. Average ");
        System.out.println("4. largest number ");
        System.out.println("5. smallest number");
        
        System.out.println("6. Reverse Displey");
        System.out.println("7. Exit ");
        int choice = sc.nextInt();

        System.out.println("you choice is " +choice);

        switch (choice)

        {
            case 1:
                for ( int i = 0 ; i < arr.length ; i++)
              {
                System.out.println("your number " + (i+1) +" is :" +arr[i]);

              }           
                break;

            case 2:
                int sum = 0;
                 for ( int i = 0 ; i < arr.length ; i++)
                 {
                    
                   
                    sum += arr[i];
                 }
                  System.out.println("sum is " +sum);
                 break;
                
            case 3:
                 int s= 0;
               for ( int i = 0 ; i < arr.length ; i++)
                 {
                   
                    s += arr[i];
                   
                 } 
                  float avg = (s / num)  ;
                   
                  System.out.println("average is :" +avg);
                 break;

            case 4:
                 int max = arr[0];
        for ( int i = 0 ; i < arr.length ; i++)
        {
           if (arr[i] >max)
           {
          
            max = arr[i];
           }
          
        }
         System.out.println("Largest Num is " +max);
                 break ;

            case 5:
                    int min= arr[0];
                for ( int i = 0 ; i < arr.length ; i++)
                 {
                     if (arr[i] < min)
                         {
                            
                             min = arr[i];
                         }
                          
                 }  
                 System.out.println("smallest Num is " +min);                 
                break ;

            case 6:
                for ( int i = arr.length - 1; i>=0 ; i--)
                {
                    System.out.println(arr[i]);
                }   
                break;

            case 7:
                System.out.println("MENU is exited successfully...........");     
                break;

            default:
                System.out.println("choice is invalid .........");
                break;

                    

                    
        }

     
       sc.close();


    }
}