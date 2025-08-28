public class MergeString {
    
        public static void main(String[] args) {
            String str_1="nmh";
            String str_2="pqr";
            String res=" ";
            int i=0;
            int j=0;
            while (i<=str_1.length()-1 && j<=str_2.length()-1) {
                res=res+str_1.charAt(i++);
                res=res+str_2.charAt(j++);
                
                
            }
            System.out.println(res);
        }
        
    }
    

