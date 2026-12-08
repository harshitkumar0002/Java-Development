import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        System.out.println("Welcome to Calculator Program in Java...");
        System.out.print("\n");
        
        Scanner sc= new Scanner(System.in);
        
        System.out.print("Enter Any 1st Number: ");
        int num1= sc.nextInt();

        System.out.print("Enter 2nd Number: ");
        int num2= sc.nextInt();

        System.out.println("=====================================================================");

        System.out.println("\nSUM :");
        System.out.println("Sum of " +num1 +" And " +num2 +" is: "+ (num1+num2));

        System.out.println("\nDIFFERENCE :");
        System.out.println("Difference of " +num1 +" And " +num2 +" is: "+ (num1-num2));
        
        System.out.println("\nMULTIPLICATION :");
        System.out.println("Multipliocation of " +num1 +" And " +num2 +" is: "+ (num1*num2));
        
        System.out.println("\nDIVISION :");
        System.out.println("Quotient of " +num1 +" And " +num2 +" is: "+ (num1/num2));
        System.out.println("Remainder of " +num1 +" And " +num2 +" is: "+ (num1%num2) +"\n");

        sc.close();
    }    
}