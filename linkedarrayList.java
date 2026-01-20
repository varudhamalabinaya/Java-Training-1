import java.sql.SQLOutput;
import java.util.*;
public class linkedarrayList {
    


    public static void main(String[] args) {
       Set<Integer> ls=new LinkedHashSet<>();
       ls.add(90);
       ls.add(28);
       ls.add(66);
       ls.add(83);
        System.out.println(ls);
        System.out.println(ls.isEmpty());
        System.out.println(ls.contains(1));
        System.out.println(ls.remove(83));
        System.out.println(ls);
        System.out.println(ls.size());
    }
}

