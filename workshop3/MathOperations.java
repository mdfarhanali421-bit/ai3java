package workshop3;
import java.util.Scanner;


/**
 * Write a description of class MathOperations here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MathOperations
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the firstnumber:");
        int a=sc.nextInt();
        System.out.println("Enter the secondnumber:");
        int b=sc.nextInt();
        
        boolean equal=(a==b);
        boolean greater=(a<b);
        
        System.out.println("a==b:"+equal+ "\n" +"a<b:"+greater);
        
        
        
        
        
        
        
    }
    
}