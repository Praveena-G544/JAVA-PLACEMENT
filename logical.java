public class logical{
    public static void main(String[] args){
        int attendance=80;
        boolean feepaid=true;
        System.out.println(attendance>75 && feepaid==true);

        boolean hasid=true;
        boolean haspass=false;
        System.out.println(hasid || haspass);

        boolean ispresent=true;
        System.out.println(!ispresent);
    }
    
}
