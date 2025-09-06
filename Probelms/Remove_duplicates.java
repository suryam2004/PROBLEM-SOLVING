public class Remove_duplicates {
    public static void main(String[] args) {
        int[] a={1,2,2,3,4,5};
        int j=0;
        for(int i=1;i<a.length;i++){
            if(a[j]!=a[i]){
                j++;
                a[j]=a[i];

            }
        }
        System.out.println(j+1);
    }
    
}
