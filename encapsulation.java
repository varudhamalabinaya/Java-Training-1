
class encapsulation {
    public static void main(String[] args) {
        BankDB obj=new BankDB();
        obj.setname("Abii");
        System.out.println(obj.getname());
        obj.setnumber(9832746);
        System.out.println(obj.getnumber());
        obj.setpin(987);
        System.out.println(obj.getpin());

        
    }
}
class BankDB{
    private String name;
    void setname(String a){
        this.name=a;  
    }
    String getname(){
        return name;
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