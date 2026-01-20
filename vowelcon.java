import java.util.*;
class vowelcon {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String vowel="aeiouAEIOU";
        int vowc=0, cc=0;
        for(int i=0;i<str.length();i++){
            if(vowel.indexOf(str.charAt(i))!=-1){
                vowc++;
            }else{
                cc++;
            }
    System.out.println(vowc);
            System.out.println(cc);
        }
        
    }
}