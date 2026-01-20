import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

class linkedList{
    public static void main(String[] args) {
        List<String> ls=new LinkedList<>();
        ls.add("h1");
        ls.add("h2");
        ls.add("H3");
        for(String str:ls){
            System.out.println(str);

        }
        System.out.println("Specific thing: "+ls.get(1));
        System.out.println("Removed: "+ls.remove(2));
        System.out.print("Checking whether its empty: "+ls.isEmpty());



    }
}