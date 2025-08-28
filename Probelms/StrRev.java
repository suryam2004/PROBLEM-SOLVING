import java.util.Arrays;
import java.util.Scanner;
public class StrRev {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter a String: ");
        String name=s.nextLine();
        int c=0;
        char str_arr[]=new char[name.length()];
        for(int i=name.length()-1;i>=0;i--){
            str_arr[c++]+=name.charAt(i);

        }
        System.out.println(Arrays.toString(str_arr));
        
    }
    
}
