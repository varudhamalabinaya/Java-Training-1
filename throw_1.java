import java.util.*;
class throw_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int b=10;
        if(b==2){
            throw new ArithmeticException("Hello");
        }else{
            throw new NullPointerException("Error");
        }
    }
}