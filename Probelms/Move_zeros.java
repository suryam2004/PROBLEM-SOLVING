import java.util.Arrays;

public class Move_zeros {
    public static void Move_zeros_to_end(int[] arr){
        int result[]=new int[arr.length];
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                result[index]=arr[i];
                index++;
            }
        }
        for(int i=index;i<arr.length;i++){
            result[index++]=0;
        }
        System.out.println(Arrays.toString(result));
    }
    public static void main(String[] args) {
        int[] arr={0,2,3,0,4,0,1,0};
        Move_zeros_to_end(arr);
    }
    
}
