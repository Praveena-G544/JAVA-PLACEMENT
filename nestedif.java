import java.util.Scanner;
public class nestedif {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your marks:");
        int mark =sc.nextInt();
        if (mark>40){
            System.out.println("Passed");
            if (mark>=80){
                System.out.println("Grade A");

            }else{
                System.out.println("Grade B");
            
            }
        }else{
            System.out.println("Failed");
        }
        sc.close();
    }

    
}
