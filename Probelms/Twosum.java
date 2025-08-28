import java.util.Arrays;
import java.util.Scanner;
public class Twosum {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter array size");
        int size=s.nextInt();
        int arr[]=new int[size];
        int index_arr[]=new int[2];
        System.out.println("Enter an array");
        for(int i=0;i<arr.length;i++){
            arr[i]=s.nextInt();
        }
        System.out.println("Enter a target value");
        int target=s.nextInt();
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                   index_arr[0]=i;
                   index_arr[1]=j;
                   break; 

                }
            }
        }
        System.out.println(Arrays.toString(index_arr));
        
    }
    
}
