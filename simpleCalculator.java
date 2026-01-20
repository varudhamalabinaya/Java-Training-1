import java.util.Scanner;
class simpleCalculator {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        System.out.print("Enter number 1: ");
        int n1=sc.nextInt();
         System.out.print("Enter number 2: ");
        int n2=sc.nextInt();
        System.out.print("Enter Character: ");
        String chy=sc.next();
        char ch=chy.charAt(0);
        
        switch(ch){
            case '+':
                add(n1,n2);
                break;
            case '-':
                sub(n1,n2);
                break;
            case'*':
                pro(n1,n2);
                break;
            default:
            System.out.print("***Try again***");
        }}
        static void add(int n1,int n2){
            System.out.println(n1+n2);
        }
        static void sub(int n1,int n2){
            System.out.println(n1-n2);
        }
        static void pro(int n1,int n2){
            System.out.println(n1*n2);
        }
        
    
}