import java.util.Scanner;

/**
 * Write a description of class CalculatorExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CalculatorExample
{ 
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter one number");
        int onenumber=sc.nextInt();
        System.out.println("Enter second number");
        int secondnumber=sc.nextInt();
        int diff=onenumber-secondnumber;
        int multiple=onenumber*secondnumber;
        int divide=onenumber%secondnumber;
        int modulas=onenumber/secondnumber;
        int sum=onenumber+secondnumber;
        
        System.out.println("sum"+sum);
        System.out.println("diff" +diff);
        System.out.println("multiple" +multiple);
        System.out.println("divide"+divide);
        System.out.println("modulas"+modulas);
        int greatest=(onenumber>secondnumber)?onenumber:secondnumber;
         System.out.println("greatest number is"+greatest);
         sc.close();
        
        
        
        
        
        
    }

}