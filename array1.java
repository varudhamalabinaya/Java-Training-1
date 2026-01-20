import java.util.Scanner;
class array1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name1="ANBU";
        String name2="RAJAN";
        String name3="SENTHAL";
        String name4="MUTHU";
        System.out.print("Enter the name: ");
        String input=sc.next();
        if(input==name1){
            System.out.println("Hai Anbu ");
        }
        else if(input==name2){
            System.out.println("Hai Rajan ");
        } else if(input==name3){
            System.out.println("Hai Senthal ");
        }else{
            System.out.println("Muthu!!");
        }
        
    }
}