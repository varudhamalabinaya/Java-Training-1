import java.util.Scanner;
class multilevel {
    public static void main(String[] args) {
        parent obj1=new parent();
        obj1.method1();
    }
}
class parent extends grandf{
    public static void methods(){
        System.out.println("this is a parent class!!");
    }
}
class child extends parent{
    public static void method(){
        System.out.println("this is a child class!!");
    }
}
class grandf{
    public static void method1(){
        System.out.println("this is a grand father class!!");
    }
}