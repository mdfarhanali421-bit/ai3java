import java.util.Scanner;

/**
 * Write a description of class NameExample here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NameExample
{
    public static void main(String[]arg)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Student Name");
        String StudentName=sc.nextLine();
    
        System.out.println("Age");
        int Age=sc.nextInt();
        System.out.println("gpa");
        double gpa=sc.nextDouble();
        System.out.println("Student Nmae"+StudentName);
        System.out.println("Age"+Age);
        System.out.println("gpa"+gpa);
        
        
        
    }
    
}