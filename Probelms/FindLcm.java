import java.util.Scanner;
public class FindLcm {
   public static int findgcd(int num_1,int num_2){
    while(num_2!=0){
        int temp=num_2;
        num_2=num_1%num_2;
        num_1=temp;
    }
    return num_1;
   }
   public static int findlcm(int a,int b){
     return((a*b)/findgcd(a,b));
   }
   public static void main(String[] args) {
      Scanner s=new Scanner(System.in);
      System.out.print("Enter a first number: ");
      int a=s.nextInt();
      System.out.print("Enter a second number: ");
      int b=s.nextInt();
      int lcm=findlcm(a,b);
      System.out.println("Lcm of"+a +"and"+b+"is"+lcm);
   }
    
}




