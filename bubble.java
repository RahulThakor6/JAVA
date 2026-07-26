import java.util.Scanner;
public class bubble{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========== USER MENU ==========");
        System.out.println("");
        System.out.println("1. ascending order ");
        System.out.println("2. descending order ");
        System.out.println("3. Exit ");
        System.out.println("");
        System.out.println("Enter your choice :");
        int choice = sc.nextInt();

        switch (choice)
        {
            case 1:
                System.out.println("Enter how many numbers :");
                int num1 = sc.nextInt();
                  sc.nextLine();

                 System.out.println("Enter the numbers :");
                 int [] arr = new int[num1];
                 for (int i = 0 ; i< arr.length ; i++)
                 { 
                    arr[i] = sc.nextInt(); 
                 }

                     for (int j = 0 ; j < arr.length ; j++)
                      {
                         if (arr[j] > arr[j+1])
                         {
                             int temp = arr[j];
                             arr[j] = arr [j+1];
                             arr [j+1] = temp;
                         }
                      }
                  

                    System.out.println("Array is sorted."); 
                    for (int asc : arr)
                     { 
                        
                         System.out.print(asc+ " ");
                     } 
                     break;

            case 2:

                  System.out.println("Enter how many numbers :");
                  int num2 = sc.nextInt();
                  sc.nextLine();
                 System.out.println("Enter the numbers :");
                 int [] ar = new int[num2];
                 for (int i = 0 ; i< ar.length ; i++)
                 { 
                    ar[i] = sc.nextInt(); 
                 }
                     for (int j = 0 ; j < ar.length  ; j++)
                      {
                         if (ar[j] < ar[j+1])
                         {
                             int temp = ar[j];
                             ar[j] = ar [j+1];
                             ar [j+1] = temp;
                         }
                      }
                  

                    System.out.println("Array is sorted."); 
                    for (int dsc : ar)
                     { 
                        
                         System.out.print(dsc +" ");
                     } 
                     break;

            case 3:
                System.out.println("Menu is exited ......");
                break;

            default:
                System.out.println("Invalid choice");
                break;
        }
        sc.close();               

        }

    }
