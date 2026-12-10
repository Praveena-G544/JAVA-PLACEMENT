import java.util.Scanner;
public class practice9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter your age:");
        int age=sc.nextInt();
        sc.nextLine();
        
        System.out.print("did you have citizenship?");
        String  status=sc.nextLine();
        
        if (age>=18){
            System.out.println("Your Age is permitted");
            if(status.equals("yes")){
                System.out.println("You are eligible to vote");
            }else{
                System.out.println("You are not eligible to vote due to unpermitted citizenship status");

            }
        }
        else{
             System.out.println("You are not eligible to vote");
        }

    }
}
