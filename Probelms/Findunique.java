import java.util.Scanner;
public class Findunique {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Size: ");
        int size=s.nextInt();
        int arr[]=new int[size];
        int count_arr[]=new int[100];
        System.out.println("Enter an array:");
        for(int i=0;i<size;i++){
            arr[i]=s.nextInt();
        }
        for(int i=0;i<size;i++){
            count_arr[arr[i]]+=1;

        }
        for(int i=0;i<count_arr.length;i++){
            if(count_arr[i]==1){
                System.out.print(i+" ");
            }
        }


    }
    
}
