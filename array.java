import java.util.Scanner;
public class array{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Enter te numbers for sum :");
        int a = sc.nextInt();
       
        int [] num = new int[a];
        int sum =0;
        System.out.println(" enter your numbers " +a);
        
        
        for(int i=0; i<a;i++)
        {
             num[i] = sc.nextInt();
             sum += num [i];

        }
          System.out.println("sum of all element :" +sum);
       
       
      
        sc.close();

            
    }
}