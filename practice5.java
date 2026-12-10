import java.util.Scanner;
public class practice5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number");
        int num=sc.nextInt();
        if(num>=0){
            System.out.println("number entered successfully ");
            if (num==0){
                System.out.println("Nither positive nor negative");
            }else{
                System.out.println("positive number");
            }
        }else{
            System.out.println("Negative");
        }
    
    }

}