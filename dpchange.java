import java.util.Scanner;
public class dpchange {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("how do you want to change your dp (direct/ or by settings): ");
        String option=sc.nextLine();
        if(option.equalsIgnoreCase("Direct")){
            Change sb=new Change();
            sb.dpChange();
        }else{
            settings go=new settings();
            go.work();
        }
    }
}
class Change{
    public void dpChange(){
                System.out.println("***Dp changed successfully!!***");

    }
}
class settings{
    public void work(){
    System.out.println("1.Chat"+"\n"+"2.dp change");
     Scanner sn=new Scanner(System.in);
    System.out.print("Enter your choice: ");
    String st=sn.nextLine();
    if(st.equalsIgnoreCase("dp change")){
        Change sb=new Change();
            sb.dpChange();
    }else{
        System.out.println("***Enter valid thing***");
   
    
    }
}}