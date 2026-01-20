import java.util.Scanner;
class problem1 {
    public static void main(String[] args) {
        System.out.println("CAFE!!");
        int momos=120;
        int milkshake=75;
        int chocolates=150;
        int chocoBar=250;
        Scanner sc=new Scanner(System.in);
        System.out.println("1.momos"+"2.milkskahe"+"3chocolates"+"4.chocoBar");
        System.out.println("Your order:");
       int pro=sc.nextInt();
        int count=sc.nextInt();
        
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
        
    }
}