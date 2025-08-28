import java.util.Scanner;
public class FindMax {

      public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Array size: ");
        int size=s.nextInt();
        int arr[]=new int[size];
        int small=0;
        System.out.println("Enter Array Elements: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=s.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            int max=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>arr[max]){
                    max=j;
                    
                    
                }
                // System.out.println(arr[min]);
                // break;
                            
        }
        System.out.println("Largest Element is:"+arr[max]);
                break;
     }
   
   }
}