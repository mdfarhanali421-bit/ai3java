package workshop3;
import java.util.Scanner;


/**
 * Write a description of class converstion here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class converstion
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("take second as input from user:");
        int second=sc.nextInt();
        
        int hours=second/3600;
        int minute=second%3600;
        int totalsecond=second%60;
        
        System.out.println(hours+": "+minute +":"+totalsecond);
        
        
        
    }
}