import java.util.Scanner;
public class input{
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter your name:");
            String name=sc.nextLine();
            
            System.out.print("Enter your age:");
            int age=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter your marks:");
            int marks=sc.nextInt();
            sc.nextLine();
            System.out.print("Enter your subject:");
            String subject=sc.nextLine();
            sc.nextLine();
            System.out.println("name " +name);
            System.out.println("age " +age);
            System.out.println("marks " +marks);
            System.out.println("subject " +subject);
        }
    }
}
