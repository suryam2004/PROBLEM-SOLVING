import java.util.Arrays;

public class Duplicate {
    public static void main(String[] args) {
        int[] array={2,3,2,4,3};
        int[] count=new int[array.length];
        for(int i=0;i<array.length;i++){
            
                count[array[i]]+=1;
            }
        
        for(int i=0;i<count.length;i++){
            if(count[i]>1){
               System.out.println(i);
            }
        }
        
    
    }
}

