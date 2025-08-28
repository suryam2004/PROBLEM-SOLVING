import java.util.Scanner;
public class Primeornot {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a number to check prime or not: ");
        int num=s.nextInt();
        int count=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count++;
            }
        
        }
        if(count==2){
                System.out.println(num+" "+ "is prime");
                
            }
            else{
                System.out.println(num+" "+ "is not prime");
            }
        
    }
    
}
