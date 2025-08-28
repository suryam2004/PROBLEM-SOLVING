import java.util.Scanner;
public class Palindrome {

    public static void main(String[] args) {

        Scanner s=new Scanner(System.in);
        System.out.print("Enter a String to check palindrome or not: ");
        String str=s.nextLine();
        String rs=str.replaceAll("[^A-Za-z0-9]","");
        String lc=rs.toLowerCase();
        String result="";
        for(int i=lc.length()-1;i>=0;i--){
            result+=lc.charAt(i);
        }
        System.out.println(result.equals(lc));
        
    }
}
