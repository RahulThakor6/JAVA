import java.util.Scanner;
public class calmethod{
 public static void add(Float a , Float b){
   
 System.out.println("addition is :"+ (a + b));
 }
 public static void sub(Float a , Float b){
   
 System.out.println("Subtraction is :" +(a - b));
 }
 public static void mul(Float a , Float b){
   
 System.out.println("Multiplication is :" +(a * b));
 }
 public static void div(Float a , Float b){
   
 System.out.println(" Division is :" +(a / b));
 }

 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number :");
    Float a = sc.nextFloat();

    System.out.println("Enter the secont number :");
    Float b = sc.nextFloat();

    add(a, b);
    sub(a, b);
    mul(a, b);
    div(a, b);
 }    
 }


 