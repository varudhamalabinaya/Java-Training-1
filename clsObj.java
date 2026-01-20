// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class clsObj {
    public static void main(String[] args) {
        a c1=new a();
        c1.cls1();
    }}
    class a{
        public void cls1(){
            System.out.println("This class 1 called successfully!!!");
            b c2=new b();
            c2.cls2();
        }
        
    }
class b{
        public void cls2(){
             System.out.println("This class 2 called successfully!!!"); 
              c c3=new c();
            c3.cls3();
        }
    }
class c{
     
        public void cls3(){
             System.out.println("This class 3 called successfully!!!");
             d c4=new d();
            c4.cls4();
        }
    }
class d{
        public void cls4(){
             System.out.println("This class 4 called successfully!!!");
        }
    }
class e{
        public void cls5(){
             System.out.println("This class 5 called successfully!!!");
        }
    }
