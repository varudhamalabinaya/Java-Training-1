
class abstraction {
    public static void main(String[] args) {
       box obj=new king();
       obj.map1();
       obj.map2();
       box obj1=new Queen();
       obj1.map1();
       obj1.map2();
       box obj2=new theif();
       obj2.map1();
       obj2  .map2();
       
    }
}
abstract class box{
     abstract void map1();
     abstract void map2();
}
class king extends box{
    public  void map1(){
        System.out.println("Hyyy gold is here");
    }
    public void map2(){
        System.out.println("Hyyy diamond is here");
    }
}
class Queen extends box{
    public  void map1(){
        System.out.println("I'm queen, gold is here");
    }
    public void map2(){
        System.out.println("I'm Queen diamond is here");
    }
}
class theif extends box{
    public  void map1(){
        System.out.println("I too know where is the gold");
    }
    public void map2(){
        System.out.println("I too know where is the diamond");
    }
}
