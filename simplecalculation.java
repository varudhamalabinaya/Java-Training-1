// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class simplecalculation {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the number a: ");
       int a=sc.nextInt();
       System.out.print("Enter the number b: ");
       int b=sc.nextInt();
       Addition obj1=new Addition();
       obj1.add(a,b);
       Subtraction obj2=new Subtraction();
       obj2.sub(a,b);
       Product obj3=new Product();
       obj3.pro(a,b);
    }
}
class Addition{
    public void add(int a ,int b){
        System.out.println(a+b);
    }
}
class Subtraction{
    public void sub(int a ,int b){
        System.out.println(a-b);
    }
}
class Product{
    public void pro(int a ,int b){
        System.out.println(a*b);
    }
}