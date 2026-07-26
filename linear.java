import java.util.Scanner;
public class linear{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter how many numbers you want to store :");
        int num = sc.nextInt();

        boolean found = false; 
         
         int [] arr = new int [num];
         System.out.println(" Enter the numbers :");
         for (int i=0 ; i<num ; i++)
         {
            arr [i] = sc.nextInt();
         }

         System.out.println("");
         System.out.println("========== Search Menu ==========");

         System.out.println("1. Show the number ");
         System.out.println("2. Search the number");
         System.out.println("3. find the position ");
         System.out.println("4. Exit ");

         System.out.println("");
         System.out.println("Enter your choice ");
         int choice = sc.nextInt();

         switch (choice)
         {
            case 1:
                System.out.println(" your numbers is :");
                for (int i = 0 ; i < num ; i++)
                {
                    System.out.print( arr[i]+" ");

                }
                break;
            case 2:
                        System.out.println("Enter the value to found :");
        int value = sc.nextInt();

        for (int i =0; i< num; i++ )
        {
            if(arr[i] == value)
            {
                System.out.println("number is exists...");
                found = true;
                break;

            }

        }
          if (!found)
          {
            System.out.println("Number is not exist...");

          }
          break;
          
          case 3:
            int position = 0;
            System.out.println("Enter the value to found :");
             int v = sc.nextInt();

             for (int i = 0 ;i<num ; i++)
             {
              int count = 0;
              if (arr[i] == v)
              {
                System.out.println("your selected num position is " +(i+1));
                found = true;
                break;
              }
             }
             if(!found)
             {
                System.out.println(" number is not exist .....");
             }
             break;

             case 4:
                System.out.println("Menu is exited....");
                break;
             default:
                System.out.println(" Enter the valid choice : ");
             }
          sc.close();;
    }

}
   