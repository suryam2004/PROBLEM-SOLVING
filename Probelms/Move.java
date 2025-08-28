import java.util.Arrays;
class ZerostoEnd{
    void Movezerostoend(int[] array){
        int[] res_array=new int[array.length];
        int count=0;
        for(int i=0;i<array.length;i++){
            if(array[i]!=0){
                res_array[count]=array[i];
                count++;
            }
            
    
        }
        for(int j=count;j<array.length;j++){
            res_array[count++]=0;
        }
        System.out.println(Arrays.toString(res_array));

    }
}

public class Move{
    public static void main(String[] args) {
        int[] array={2,0,8,0,4,0,7,9};
        ZerostoEnd Z=new ZerostoEnd();
        Z.Movezerostoend(array);
        
        
    }
}