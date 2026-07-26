import java.util.Scanner;
public class largearray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many num :");
        int num = sc.nextInt();
        sc.nextLine();
        

        int [] arr = new int[num];
        System.out.println("Enter the numbers :");
        for (int i = 0 ; i<arr.length ; i++)
        {
            arr [i] = sc.nextInt();
        }
        int max = arr[0];
        for ( int i = 0 ; i < arr.length ; i++)
        {
           if (arr[i] >max)
           {
          
            max = arr[i];
           }
           System.out.println("Largest Num is " +arr[i]);
        }
      sc.close();
         
       }
       

    }
