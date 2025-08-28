import java.util.Scanner;
public class Numberpalindrome {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=s.nextInt();
        int temp=num;
        int rev=0;
        while(num!=0){
            rev=rev*10+num%10;
            num=num/10;
        }
       System.out.println(rev);
       if(temp==rev){
        System.out.println(temp+": is palindrome");
       }
       else{
        System.out.println(temp+" : not palindrome");
       }
        
    }
    
}
