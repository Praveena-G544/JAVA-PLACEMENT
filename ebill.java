import java.util.Scanner;
public class ebill {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Units :");
        int unit=sc.nextInt();
        double bill;
        if(unit<=100){
            bill=unit*1.5;
            System.out.print("Bill=" + bill);
        }else if(unit<=200){
            bill=unit*2.5;
            System.out.print("Bill=" + bill);
        }else if(unit<=300){
            bill=unit*4;
            System.out.print("Bill=" + bill);
        }else{
            bill=unit*5;
            System.out.print("Bill=" + bill);
        }
    }
    
}
