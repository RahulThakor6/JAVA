import java.util.Scanner; 
public class conti{ 
    public static void main(String[] args) { 
             Scanner sc = new Scanner(System.in); 
             System.out.println("Enter last no to print:");
             int b = sc.nextInt();
             System.out.println("Enter no to skip :");
             int c = sc.nextInt();

    for (int i=1;i<=b;i++)
    {
      if(i==c)
      {
          continue;
      }
      System.out.println(i);
    }

    }
}