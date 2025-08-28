class StringRev{
   public  String Reverse_String(String name){
    String rev="";
    
    for(int i=name.length()-1;i>=0;i--){
        rev+=name.charAt(i);
        


    }
    return rev;
  }  
}
public class Reverse {

    public static void main(String[] args) {
        StringRev re=new StringRev();
    
       System.out.println(re.Reverse_String("asas")); 
        

        
    }
    
}
