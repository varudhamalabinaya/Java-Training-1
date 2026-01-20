import java.util.Scanner;
class neon {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=sc.nextInt();
      int sq=num*num;
       System.out.print("this is the square number "+sq);
       int sumOfDigit=0;
       int temp=sq;
       while(temp>0){
           int digit =temp%10;
           sumOfDigit+=digit;
           temp/=sq;
       }
       if(sumOfDigit==num){
                  System.out.println("NEON");

       }else{
                  System.out.println("NOT A NEON");

       }
    }
}