import java.util.*;
class  using_throws{
    public static void main(String[] args) {
        try{
            add();
        }
        catch(Exception e)
        {
            System.out.println("ArithmeticException");
        }
        try{
            arrayIndex();
        }
        catch(Exception e)
        {
            System.out.println("Array Index");
        }
        try{
            nullP();
        }
        catch(Exception e)
        {
            System.out.println("Null pointer");
        }
        try{
            mismatch();
        }
        catch(Exception e)
        {
            System.out.println("Input Mismatch");
        }
    }

public static void add() throws ArithmeticException {
    int a=10/0;
}
public static void arrayIndex() throws Exception{
     int arr[]=new int [4];
      arr[7]=9;
}
public static void nullP() throws Exception {
    String str=null;
    System.out.print(str.length());
}
public static void mismatch() throws Exception {
    Scanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    
}}