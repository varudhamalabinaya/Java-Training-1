import java.util.*;
class anagram {
    public static void main(String[] args) {
        String n = "listen"; 
        String m = "silent";
        char[] nchar = n.toCharArray();
        char[] mchar = m.toCharArray();
       Arrays.sort(nchar);
       Arrays.sort(mchar);
        if(Arrays.equals(nchar, mchar)){
            System.out.println("Anagram"); 
        } else {
            System.out.println("Not a Anagram");
        }
    }
}
