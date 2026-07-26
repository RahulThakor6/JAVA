import java.util.Scanner;
public class student{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter total marks of exam :");
        Float total = sc.nextFloat();

        System.out.println("Enter achirved marks by you :");
        Float marks = sc.nextFloat();

        Float per = (marks/total)*100 ;
        System.out.println("Your percentage is :" +per);

        if (per>=80)
        {
            System.out.println("A grade");
        }
        else if(per>=70)
        {
            System.out.println("B grade");
        }
        else if(per>=50)
        {
            System.out.println("C grade");
        }
        else if (per>=33)
        {
            System.out.println("D grade");
        }
        else 
        {
            System.out.println("Fail");
        }

        sc.close();

    


    }
}