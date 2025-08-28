import java.util.Arrays;
import java.util.Scanner;
public class Selection {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter Size: ");
        int size=s.nextInt();
        int [] arr=new int[size];
        System.out.print("Array Elements: ");
        for(int i=0;i<size;i++){
            arr[i]=s.nextInt();
        }

        for(int i=0;i<arr.length;i++){
            int minindex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minindex]){
                    minindex=j;
                }
            }
            int temp=arr[minindex];
            arr[minindex]=arr[i];
            arr[i]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
