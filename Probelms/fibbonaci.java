public class fibbonaci {
    public static void Find_fibbonaci(int N){
        int first=1,secound=1,thrid;
        System.out.print(first);  // 1st term (1)
        System.out.print(secound);//2nd term(1 1)
        for(int i=3;i<=N;i++){
            thrid=first+secound;//3rd term (1 1 2)
            System.out.print(thrid);
            first=secound; // this block is uesd to get N terms
            secound=thrid;

        }
    }
    public static void main(String[] args) {
        Find_fibbonaci(5);
    }
    
}
