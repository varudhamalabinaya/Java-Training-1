import java.util.Scanner;
class cafe {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("CAFE!!");
        int momos=120;
        int milkshake=75;
        int chocolates=150;
        int chocoBar=250;
        // Scanner sc=new Scanner(System.in);
       System.out.println("1.momos"+"2.milkskahe"+"3chocolates"+"4.chocoBar");
        System.out.print("Your order:");
       int pro=sc.nextInt();
       System.out.print("How much do you want ??");
        int count=sc.nextInt();
        boolean times=true;
        while(times){
             
        switch(pro){
            case 1:
            int tol=momos*count;
            System.out.println(tol);
            break;
            case 2:
            int total=milkshake*count;
            System.out.println(total);
            break;
            case 3:
            int Tot=chocolates*count;
            System.out.println(Tot);
            break;
            case 4:
                int Total=chocoBar*count;
                System.out.println(Total);
            default:
            System.out.println("***Visite us again***");
        }
        System.out.println("Do you want to order again?? ");
        String a =sc.next();
        if (a.equalsIgnoreCase("YES")){
            times=true;
        }else{
            times=false;
        }
        }
        
    }
}