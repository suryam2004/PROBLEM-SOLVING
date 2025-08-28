import java.util.Scanner;

class solution{
    public int removeDuplicate(int[] arr,int n){
        int j=0;
        for(int i=1;i<n;i++){
            if(arr[j]!=arr[i]){
                j++;
                arr[j]=arr[i];

            }

        }
        return j+1;
    }
}
public class Remove {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int []arr=new int[n-1];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        solution slo=new solution();
        slo.removeDuplicate(arr, n);
    }
}