class multiple {
    public static void main(String[] args) {
    parent obj=new parent();
    obj.brother();
    obj.brother1();
    obj.mom(); 
        }
}
class parent implements sibling1, sibling2{
    public static void mom(){
        System.out.println("I'm the mother!!");
    }
    public  void brother()
    {
        System.out.print("hi");
    }
    public  void brother1()
    {
        System.out.print("hello");
    }
    
}
interface sibling1 {
    void brother();
}
interface sibling2 {
     void brother1();
}