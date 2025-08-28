import java.util.*;

public class Ex {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int product=1;
        while(n!=0){
            product=product*(n%10);
        }
        System.out.print(product);
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
    }
}
    

