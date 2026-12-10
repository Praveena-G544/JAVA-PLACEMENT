import java.util.Scanner;
public class practice10 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter year :");
        int year=sc.nextInt();
        sc.nextLine();
        if(year%4==0 || year%40==0 && year%100!=0 ){
            System.out.println("leap year");
        }else{
            System.out.println("Not a leap year");
        }
    }
    
}
