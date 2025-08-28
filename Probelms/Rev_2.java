class Str{
    void ReverseString(String Original){
        String str=new StringBuilder(Original).reverse().toString();
        System.out.println(str);
    }
}
public class Rev_2 {
    public static void main(String[] args) {
        Str s=new Str();
        s.ReverseString("dull");
        
    }
    
}
