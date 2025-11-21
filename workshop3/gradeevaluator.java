package workshop3;
import java.util.Scanner;


/**
 * Write a description of class gradeevaluator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class gradeevaluator
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Grade");
        
        int grade=sc.nextInt();
        
        String reult=(grade>=40)?"pass":"fail";
        System.out.println("your grade reult:\n" +reult);
        
        
        
    }
}