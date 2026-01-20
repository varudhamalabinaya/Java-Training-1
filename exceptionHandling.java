import java.util.Scanner;
class exceptionHandling {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    
    try{
        //Arithmetic Exception
       // int a=10/0;
        //Array Index Out Of Bound
        // int arr[]=new int [4];
        //  arr[7]=9;
         //NullPointer Exception
        //  String str=null;
        //  System.out.print(str.length());
         //input mismatch
         int n=sc.nextInt();
         System.out.print(n);
         
    }
    catch(Exception e){
        //System.out.print("Error ");
       // System.out.print("Array Index out of bound ");
       // System.out.print("NullPointer Exception ");
        System.out.print("input mismatch");
    }
    }
}