import java.util.Scanner;
class bookTickets {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("***Welcome You can book your tickets here ***");
    int arr[][]=new int[5][5];
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print("0"+"\t");
        }
        System.out.println();
    }
  
    System.out.println("Where you want to have seat ");
      System.out.print("Enter row: ");
    int n=sc.nextInt();
      System.out.print("Enter column: ");
    int m=sc.nextInt();
    arr[n][m]=1;
    System.out.println("**finally these are the booked seats**");
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
    }
}