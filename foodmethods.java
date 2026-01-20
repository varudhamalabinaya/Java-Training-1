import java.util.Scanner;
class foodmethods {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Where you wanna go??");
        String place=sc.nextLine();
        if(place.equalsIgnoreCase("Bao")){
            Bao server1=new Bao();
            System.out.println("Welcome to Bao!!");
            System.out.print("What you wanna eat here??");
            String food=sc.nextLine();
            if(food.equalsIgnoreCase("momo")){
                server1.momo();
            }else if(food.equalsIgnoreCase("friedmomo")){
                server1.friedmomo();
            }else if(food.equalsIgnoreCase("dumplings")){
                server1.dumplings();
            }
        }else if(place.equalsIgnoreCase("KFC")){
            KFC server2=new KFC();
            System.out.println("Welcome to KFC!!");
            System.out.print("What you wanna eat here??");
            String food=sc.nextLine();
            if(food.equalsIgnoreCase("friedchicken")){
                server2.friedchicken();
            }else if(food.equalsIgnoreCase("chickenburger")){
                server2.chickenburger();
            }else if(food.equalsIgnoreCase("combo")){
                server2.combo();
            }
        }else if(place.equalsIgnoreCase("WowMomos")){
            wowmomos server3 = new wowmomos();
            System.out.println("Welcome to Wow Momos!!");
            System.out.print("What you wanna eat here?? ");
            String food = sc.nextLine();
            if(food.equalsIgnoreCase("honeypotato")){
                server3.Honeypotato();
            }else if(food.equalsIgnoreCase("chickenwrappedprawns")){
                server3.ChickenWrappedPrawns();
            }else if(food.equalsIgnoreCase("cheesypaneer")){
                server3.cheesyPanner();
            }
        }
        else if(place.equalsIgnoreCase("FruitBae")){
            fruitBae server4 = new fruitBae();
            System.out.println("Welcome to FruitBae!!");
            System.out.print("What you wanna eat here?? ");
            String food = sc.nextLine();
            if(food.equalsIgnoreCase("triplechocolate")){
                server4.triplechocolate();
            }else if(food.equalsIgnoreCase("nuttycrunch")){
                server4.nuttycrunch();
            }else if(food.equalsIgnoreCase("chocobar")){
                server4.chocoBar();
            }
        }
        else if(place.equalsIgnoreCase("DrunkenMonkey")){
            drunkenmonkey server5 = new drunkenmonkey();
            System.out.println("Welcome to Drunken Monkey!!");
            System.out.print("What you wanna eat here?? ");
            String food = sc.nextLine();
            if(food.equalsIgnoreCase("smoothie")){
                server5.smoothie();
            }else if(food.equalsIgnoreCase("chocosmoothie")){
                server5.chocosmoothie();
            }else if(food.equalsIgnoreCase("figndhoney")){
                server5.figndhoney();
            }
        }
        else {
            System.out.println("*** Try with some valid restaurant name ***");
        }
        
        
        
    }
}
class Bao{
    public void momo(){
        System.out.print("Your momo is ready!!!");
    }
    public void friedmomo(){
        System.out.print("Your fried momo is ready!!!");
    }
    public void dumplings(){
        System.out.print("Your dumplings are ready!!!");
    }
}
class KFC{
    public void friedchicken(){
        System.out.print("Your friedchicken is ready!!!");
    }
    public void chickenburger(){
        System.out.print("Your Chicken Burger is ready!!!");
    }
    public void combo(){
        System.out.print("Your combo is ready!!!");
    }
    
}
class wowmomos{
    public void Honeypotato(){
        System.out.print("Your Honey Potato is ready!!!");
    }
    public void ChickenWrappedPrawns(){
        System.out.print("Your Chicken Wrapped Prawns is ready!!!");
    }
     public void cheesyPanner(){
        System.out.print("Your Cheesy Panner is ready!!!");
    }
}
class fruitBae{
    public void triplechocolate(){
        System.out.print("Your triplechocolate is ready!!!");
    }
    public void nuttycrunch(){
        System.out.print("Your nuttycrunch is ready!!!");
    }
     public void chocoBar(){
        System.out.print("Your chocoBar is ready!!!");
    }
    
}
class drunkenmonkey{
     public void smoothie(){
        System.out.print("Your smoothie is ready!!!");
    }
    public void chocosmoothie(){
        System.out.print("Your choco smoothie is ready!!!");
    }
    public void figndhoney(){
        System.out.print("Your figndhoney shake is ready!!!");
    }
    
}