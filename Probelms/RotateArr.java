import java.util.Arrays;
import java.util.Scanner;
public class RotateArr {
    public static void main(String[] args) {
        
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Array size");
        int size=s.nextInt();
        System.out.println("Enter K Value: ");
        int k=s.nextInt();
        int arr[]=new int[size];
        int ro_arr[]=new int[arr.length];
        int c=0;
        System.out.println("Enter Array values: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=s.nextInt();

        }
        for(int i=k;i<arr.length;i++){
            ro_arr[c]+=arr[i];
            c++;
        }
        for(int i=0;i<k;i++){
            ro_arr[c]+=arr[i];
            c++;
        }
        System.out.println("Rotated Array:" +Arrays.toString(ro_arr));
     }
     
    
}
