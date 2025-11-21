import java.util.Scanner;

/**
 * Write a description of class UserinputExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class UserinputExample
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first Number");
        int firstNumber=sc.nextInt();
        System.out.println("Enter the first Number");
        int secondNumber=sc.nextInt();
        
        int sum=firstNumber+secondNumber;
        System.out.println("the sum of two valueis "+sum);
        
         
         int bigger=(firstNumber>secondNumber)?firstNumber:secondNumber;
         System.out.println("bigger number is"+bigger);
         sc.close();
        
    }
    
}