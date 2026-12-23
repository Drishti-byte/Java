/*program to take input*/
import java.util.Scanner;
public class input {
    public static void main(String args[])
    {
        try (Scanner sc = new Scanner(System.in)) 
        {
            System.out.println("Enter name: ");
            String name = sc.nextLine();
            System.out.println("Your name is "+name);
        }
    }
}