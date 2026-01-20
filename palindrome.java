import java.util.*; 
class palindrome
 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = "listen"; 
        // String m="silent";
        StringBuilder str=new StringBuilder(n);
        // String str1 = str.toString();
        // String rev=str1.reverse();
        String normal=str.toString();
        String rev=str.reverse().toString();
        if(normal.equals(rev)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a palindrome");
        }

        
        
        
    }
}
