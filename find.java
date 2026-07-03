import java.util.Scanner;
public class find{
    String evenorodd(int num)
    {
     if(num<35)
     {
        String a= "fail";
        return a;
     }
     else{
        String b="pass";
        return b;
     }
    }
    public static void main (String[]args){
        Scanner scan= new Scanner(System.in);
        int numb=scan.nextInt();
        find obj1=new find();
        String c= obj1.evenorodd(numb);
        System.out.println(c);
    }
}