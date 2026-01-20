import java.util.Scanner;
class bankEncapsulation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your name: ");
        String sender=sc.next();
        System.out.print("Enter the name to whom you need to send money: ");
        String receiver=sc.next();
        System.out.print("Enter the receiver number: ");
        int number=sc.nextInt();
        System.out.print("Enter the : ");
        int number=sc.nextInt();
        // BankDB obj=new BankDB();
        // obj.setname("Abii");
        // System.out.println(obj.getname());
        // obj.setnumber(9832746);
        // System.out.println(obj.getnumber());
        // obj.setpin(987);
        // System.out.println(obj.getpin());

        
    }
}
class BankDB{
    private String sender;
    void setname(String a){
        this.sender=a;
    }
    String getname(){
        return sender;
    }
    private String receiver;
    void setname(String a1){
        this.receiver=a1;
    }
    String getname(){
        return receiver;
    }
    private int number;
    void setnumber(int b){
        this.number=b;
    }
    int getnumber(){
        return number;
    }
    private int pin;
    void setpin(int p){
        this.pin=p;
    }
    int getpin(){
        return pin;
    }
    
}