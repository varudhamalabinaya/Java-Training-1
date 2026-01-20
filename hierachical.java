import java.util.Scanner;
class hierachical {
    public static void main(String[] args) {
        parent obj1=new parent();
        obj1.method1();
        child1 obj2=new child1();
        obj2.method2();
         obj2.method1();
         child2 obj3=new child2();
        obj3.method3();
         obj3.method1();
         child3 obj4=new child3();
        obj4.method4();
         obj4.method1();
    }
}
class parent {
    public static void method1(){
        System.out.println("this is a parent class!!");
    }
}
class child1 extends parent{
    public static void method2(){
        System.out.println("this is a child1 class!!");
    }
}
class child2 extends parent{
    public static void method3(){
        System.out.println("this is a child 2 class!!");
    }
}
class child3 extends parent{
    public static void method4(){
        System.out.println("this is a child 3 class!!");
    }
}