import java.util.Scanner;
public class findGCD {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter a 1st value: ");
        int a=s.nextInt();
        System.out.print("Enter a 2nd value: ");
        int b=s.nextInt();
        int gcd=0;
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
            if(b==0)
            {
                 gcd=a;
            }
        }
        System.out.println("The gcd of "+" "+a+" and "+b+" is "+gcd);
       
    }
}
