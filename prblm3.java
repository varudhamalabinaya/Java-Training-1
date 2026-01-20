import java.util.Scanner;
class prblm3 {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the number: ");
       int n=sc.nextInt();
       int sum=0;
       for(int i=0;i<=n;i++){
           sum=sum+i;
          
       }
        System.out.println(sum);
        if(sum%2==0){
            System.out.println("**Its even**");
        }
        else{
            System.out.println("**Its odd**");
        }
    }
}