import java.util.Scanner;
public class practice11 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter amount :");
        double amount=sc.nextDouble();

        System.out.print("Type of Membership:");
        String membership =sc.nextLine();
        sc.nextLine();

        if(amount>5000){
            System.out.println("eligible for discount:");
            if(membership.equals("premium")){
                double a=amount*0.20;
                System.out.println("Discount = " + (amount-a));
            }else{
                double b=amount*0.10;
                System.out.println("Discount = " + (amount-b));
            }
        
        }else{
            if(amount>=2000){
                double c=amount*0.05;
                System.out.println("Discount = " + (amount-c));
            }else{
                System.out.println("No discount applied");
            }
        }
    }
    
}
