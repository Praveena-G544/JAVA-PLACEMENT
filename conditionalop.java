
import java.util.Scanner;

public class conditionalop {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age:");
        int age = sc.nextInt();
        String eligibility = (age>=18)?"eligible":"not elligible";
        System.out.print(eligibility);
      
        }
}

