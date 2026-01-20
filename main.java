import java.util.Scanner;
class main {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int current=1000;
       System.out.print("Enter your amount:");
       int amount=sc.nextInt();
       if(amount%100==0){
           int bal=current-amount;
           System.out.println("Balance:"+bal);
       }else{
           System.out.println("***Enter your amount in 100's***");
       }
    }
}