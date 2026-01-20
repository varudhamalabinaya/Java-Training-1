 import java.util.Scanner;
class paytm {
    static String[] names = new String[100];
    static String[] password = new String[100];
    static double[] balance = new double[100];
    static int accountCount = 0;

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("WELCOME TO  BANK");
        System.out.println("1. Account Creation");
        System.out.println("2. Login to Your Account");
        System.out.println("3. Send Money");
        System.out.println("4. Balance Check");
        System.out.println("5. Exit");

        while (true) {
            System.out.print("\nEnter choice: ");
            int choice = s.nextInt();
            s.nextLine(); 
            switch (choice) {
                case 1: 
                createAcc(); 
                break;
                case 2: 
                    login();
                    break;
                case 3: 
                    sendMoney();
                    break;
                case 4: 
                    checkBal();
                    break;
                case 5: 
                    System.out.println("........Exit........"); return;
                default:
                System.out.println("Invalid Choice!");
            }
        }
    }

    static void createAcc() {
        Scanner s = new Scanner(System.in);
        
        System.out.print("Enter Your Name: ");
        names[accountCount] = s.nextLine();
        System.out.print("Enter Password: ");
        password[accountCount] = s.nextLine();
        System.out.print("Enter Initial Balance: ");
        balance[accountCount] = s.nextDouble();

        System.out.println("\nAccount created successfully!");
        System.out.println("Name: " + names[accountCount] + 
                           "\nBalance: " + balance[accountCount] + 
                           "\nPassword: " + password[accountCount]);

        accountCount++;
    }

    static int findAcc(String name, String pass) {
        for (int i = 0; i < accountCount; i++) {
            if (names[i].equals(name) && password[i].equals(pass)) {
                return i;
            }
        }
        return -1;
    }

    static void login() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Your Name: ");
        String name = s.nextLine();
        System.out.print("Enter Password: ");
        String pass = s.nextLine();

        int index = findAcc(name, pass);
        if (index != -1) {
            System.out.println("Login Successful! Welcome " + names[index]);
        } else {
            System.out.println("Invalid Name or Password!");
        }
    }

    static void sendMoney() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Your Name: ");
        String sender = s.nextLine();
        System.out.print("Enter Your Password: ");
        String pass = s.nextLine();

        int senderIndex = findAcc(sender, pass);
        if (senderIndex == -1) {
            System.out.println("Invalid Login! Cannot Send Money.");
            return;
        }

        System.out.print("Enter Receiver Name: ");
        String receiver = s.nextLine();
        int receiverIndex = -1;
        for (int i = 0; i < accountCount; i++) {
            if (names[i].equals(receiver)) {
                receiverIndex = i;
                break;
            }
        }
        if (receiverIndex == -1) {
            System.out.println("Receiver not found!");
            return;
        }

        System.out.print("Enter Amount: ");
        double amt = s.nextDouble();
        if (balance[senderIndex] >= amt) {
            balance[senderIndex] -= amt;
            balance[receiverIndex] += amt;
            System.out.println("Rs." + amt + " sent from " + sender + " to " + receiver);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    static void checkBal() {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Your Name: ");
        String name = s.nextLine();
        System.out.print("Enter Password: ");
        String pass = s.nextLine();

        int index = findAcc(name, pass);
        if (index != -1) {
            System.out.println("Your Balance: Rs." + balance[index]);
        } else {
            System.out.println("Invalid Name or Password!");
        }
    }
}






// import java.util.Scanner;
// class Main {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.print("***Welcome to Paytm Like App***");
//         System.out.print("Enter what you want to do : ");
//         int n=sc.nextInt();
//         switch(n){
//             case 1:
//                 AccountCreation();
//                 break;
//             case 2:
//                 LogIn();
//                 break;
//             case 3:
//                 SendMoney();
//                 break;
//             case 4:
//                 BalanceCheck();
//                 break;
//             case 5:
//                 Exit();
//                 break;
//             default:
//                 System.out.print("**please enter correct number**");
//         }
        
//     }
// }
// class working{
//     public static void AccountCreation(){
//         Scanner get=Scanner(System.in);
//         System.out.print("Are you want to create new account(yes/no)");
//         String ans=get.nextLine();
//         if(ans.equalsIgnoreCase("Yes")){
//             System.out.print("Name:");
//             String name=get.nextLine();
//             System.out.print("Number:");
//             int num=get.nextInt();
//             System.out.print("Password:");
//         }else{
//             System.out.print("**thank you**");
//         }
//     }
//     public static void LogIn(){
//         db obj1=new db();
//         obj1.details();
//         Scanner get1=Scanner(System.in);
//        System.out.print("Do you want to login or create: ");
//        String choice=get1.nextLine();
//        if(choice.equalsIgnoreCase("Login")){
//            System.out.print("Enter your name: ");
//            String Name=get.nextLine();
//            System.out.print("Enter your Pin: ");
//            int pin=get.nextInt();
//            for(int i=0;i<=identity.lenght;i++){
//                if(Name:identity){
//                    if(pin==Pin[i])System.out.println("Login successfull");
//                }else{
//                    System.out.println("Try again");
//                }
//            }
//        }else{
//            AccountCreation();
//            break;
//        }
//     }
//     public static void SendMoney(){
//         Scanner get2=new Scanner(System.in);
//         db obj2=new db(); 
//         obj2.details();
//          System.out.print("Enter your name: ");
//            String Name1=get.nextLine();
//            for(int i=0;i<=identity.lenght;i++){
//                if(Name1:identity){
//                    if(pin==Pin[i]){
//                        System.out.print("Enter your money: ");
//                        int money=get2.nextInt();
//                        if(money<=amount){
//                            System.out.print("Money sent!!");
//                        }else{
//                            System.out.print("Insufficient balance!!");
//                        }
//                    }
//                }else{
//                    System.out.println("Try again");
//                }
//            }
//        else{
//            AccountCreation();
//            break;
//        }
//     }
//     public static void BalanceCheck(){
//         Scanner get3=new Scanner(System.in);
//         System.out.print("Are you want to check your balance(yes/no): ");
//        //   String balchoice=
//     }
//     public static void Exit(){
//         System.out.print("**thank you**");
//     }
// }}
// class db{
//     public static void details(){
//         String identity[]={"abi","haari","harshi","sudhan"};
//         int Pin[]={234,567,345,198};
//         int amount[]={200340,90000,565000,89450};
//     }
// }