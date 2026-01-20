import java.util.Scanner;
class array2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String names[]={"anbu","rajan","senthil","guna","muthu"};
        int pin[]={234,566,987,345,231};
        int amount[]={200,300,500,450,120};
       System.out.print("Enter the name: ");
            String input=sc.nextLine();
        for(int i=0;i<=names.length;i++){
            if(names[i].equalsIgnoreCase(input));{
                System.out.print("Enter you pin: ");
                int number=sc.nextInt();
                    if(number==pin[i]){
                       
                              System.out.println("Your amount is"+amount[i]);
                }
                else
                {
                    System.out.print("Enter correct pin");
                    break;
                }
   
            }else{
                System.out.println("User not found");
                break;
            }
       
        }if(!found){
                System.out.println("***Not valid input***");
            }
       
    }
}