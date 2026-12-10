import java.util.Scanner;
public class elseif {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter mark:");
        int mark=sc.nextInt();
        if(mark<0 && mark>100){
            System.out.println("INVALID");
        }else if(mark>90){
            System.out.println("Grade A");
        }else if (mark>80){
            System.out.println("Grade B");
        }else if (mark>70){
            System.out.println("Grade C");
        }else{
            System.out.println("Failed");
        }

    }
}