import java.util.Scanner;
public class singleinheritance {
    public static void main(String[] args) {
        parent obj1 = new parent();
        obj1.methods();
        child obj2 = new child();
        obj2.method();
    }
}

class parent {
    public void methods() {
        System.out.println("this is a parent class!!");
    }
}

class child extends parent {
    public void method() {
        System.out.println("this is a child class!!");
    }
}