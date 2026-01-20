import java.util.*;
public class trim {
public static void main(String[] args) {
StringBuffer sb = new StringBuffer("Hello world");
sb.setCharAt(6,'j');
System.out.println(sb);

StringBuffer sb1 = new StringBuffer("  Hello world  ");
String res = sb1.toString().trim();
System.out.println("Before trim: '" + sb1.toString() + "'");
System.out.println("After trim: '" + res + "'");
}
}
