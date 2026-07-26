import java.util.Scanner; 
public class brea{ 
    public static void main(String[] args) { 
             Scanner sc = new Scanner(System.in); 
             System.out.println("Enter last no :");
             int b = sc.nextInt();
             System.out.println("Enter no at stop :");
             int c = sc.nextInt();

    for (int i=1;i<=b;i++)
    {
      if(i==c)
      {
break;
      }
      System.out.println(i);
    }

    }
}