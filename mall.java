import java.util.Scanner;
class mall {
    public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
        System.out.println("Welcome!!!!");
        System.out.println("1. trends"+"\n"+"2.Bao "+"\n"+"3.Max"+"\n"+"4.Grocery");
        System.out.print("Where you wanna go??? ");
        int place=sc.nextInt();
        switch(place){
            case 1:
                trends();
                break;
            case 2:
                bao();
                break;
            case 3:
                max();
                break;
            case 4:
                grocery();
                break;
            default:
            System.out.println("***visit us again***");
        }
        System.out.println("***Thanks for coming***");
    }
    static void trends(){
        Scanner sb=new Scanner(System.in);
        int maxi=999;
        int pants =699;
        int tshirts=499;
        System.out.println("1.maxi"+"\n"+"2.pants"+"\n"+"3.tshirts");
        System.out.print("What you gonna buy: ");
        int product=sb.nextInt();
        System.out.print("Can you tell me the count ?? ");
        int count =sb.nextInt();
        switch(product){
            case 1:
            int tol=maxi*count;
            System.out.println(tol);
            break;
            case 2:
            int total=pants*count;
            System.out.println(total);
            break;
            case 3:
            int Tot=tshirts*count;
            System.out.println(Tot);
            break;
            default:
            System.out.println("***Visit us again***");
        }
        
    }
     static void bao(){
         Scanner sv=new Scanner(System.in);
         int momos=99;
         int milkshake=190;
         int chocolates=150;
         int chocoBar=59;
         System.out.println("1.momos"+"\n"+"2.milkshake"+"\n"+"3.chocolates"+"\n"+"4.chocoBar");
         System.out.print("what you wanna eat?? ");
         int pro=sv.nextInt();
         System.out.print("Can you tell me the count ?? ");
         int C=sv.nextInt();
          switch(pro){
            case 1:
            int tol=momos*C;
            System.out.println(tol);
            break;
            case 2:
            int total=milkshake*C;
            System.out.println(total);
            break;
            case 3:
            int Tot=chocolates*C;
            System.out.println(Tot);
            break;
            case 4:
                int Total=chocoBar*C;
                System.out.println(Total);
            default:
            System.out.println("***Visit us again***");
        }
        
    }
     static void max(){
         Scanner sm=new Scanner(System.in);
         int dress=999;
        int skirt =699;
        int material=499;
        System.out.println("1.dress"+"\n"+"2.skirt"+"\n"+"3.material");
        System.out.print("What you gonna buy here: ");
        int product=sm.nextInt();
        System.out.print("Can you tell me the count ?? ");
        int count =sm.nextInt();
        switch(product){
            case 1:
            int tol=dress*count;
            System.out.println(tol);
            break;
            case 2:
            int total=skirt*count;
            System.out.println(total);
            break;
            case 3:
            int Tot=material*count;
            System.out.println(Tot);
            break;
            default:
            System.out.println("***Visit us again***");
        }}
   
     static void grocery(){
        Scanner sg=new Scanner(System.in);
        int pencil=10;
        int eraser=15;
        int notebook=50;
        int stickynotes=25;
         System.out.println("1.pencil"+"\n"+"2.eraser"+"\n"+"3.notebook"+"\n"+"4.stickynotes");
        System.out.print("What you gonna buy here: ");
        int product=sg.nextInt();
         System.out.print("Can you tell me the count ?? ");
        int count =sg.nextInt();
        switch(product){
            case 1:
            int tol=pencil*count;
            System.out.println(tol);
            break;
            case 2:
            int total=eraser*count;
            System.out.println(total);
            break;
            case 3:
            int Tot=notebook*count;
            System.out.println(Tot);
            break;
            case 4: 
                int to=stickynotes*count;
                System.out.println(to);
            default:
            System.out.println("***Visit us again***");
        }
    }
}