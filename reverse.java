import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num =sc.nextInt();
        int original=num;
        int reverse =0;
        while(num!=0){
            int digit=num%10;
            reverse=(reverse*10)+digit;
            num=num/10;
        }
        System.out.println("The original number:"+original);
        System.out.println("The reverse number:"+reverse);
        //palindrome means 
        //  if(original==reverse){
        //     System.out.println("Its a palindrome!!");
        // }else{
        //     System.out.println("Its not a palindrome!!");
        // }
    }
}