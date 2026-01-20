class overidding {
    public static void main(String[] args) {
        A obj=new A();
        obj.add();
    }
}
class A{
    public void add(){
        System.out.println("Method from class A");
    }
}
class B extends A{
    public void add(){
        System.out.println("Method from class B");
    }
}   

