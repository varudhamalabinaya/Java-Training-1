import java.util.Scanner;
class v2booktickets {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("***Welcome You can book your tickets here ***");
    System.out.println("1. Coolie "+"\n"+"2.LEO"+"\n"+"3.Idly Kadai");
    System.out.print("Which movie you want to watch: ");
    int movie=sc.nextInt();
    switch(movie){
        case 1:
            coolie();
            break;
        case 2:
            leo();
            break;
        case 3: 
            idlykadai();
            break;
        default:
            System.out.print("Will see you later!!!!");
    }}
    //movie one
     static void coolie(){
         Scanner sb=new Scanner(System.in);
        int arr[][]=new int[5][5];
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print("0"+"\t");
        }
        System.out.println();
    }
  System.out.print("How many seat you are going to book: ");
  int seat=sb.nextInt();
    System.out.println("Where you want to have seat ");
    while(seat!=0){
      System.out.print("Enter row: ");
    int n=sb.nextInt();
      System.out.print("Enter column: ");
    int m=sb.nextInt();
    arr[n][m]=1;
    
    seat--;
    }
    System.out.println("**finally these are the booked seats for Coolie**");
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
    
    
         
     }
    //movie two
     static void leo(){
          Scanner sd=new Scanner(System.in);
        int arr[][]=new int[5][5];
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print("0"+"\t");
        }
        System.out.println();
    }
    
    System.out.print("How many seat you are going to book: ");
  int seat=sd.nextInt();
    System.out.println("Where you want to have seat ");
    while(seat!=0){
      System.out.print("Enter row: ");
    int n=sd.nextInt();
      System.out.print("Enter column: ");
    int m=sd.nextInt();
    arr[n][m]=1;
    
    seat--;
    }
   
    System.out.println("**finally these are the booked seats for Coolie**");
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
    }
    //movie three
    static void idlykadai(){
         Scanner se=new Scanner(System.in);
        int arr[][]=new int[5][5];
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print("0"+"\t");
        }
        System.out.println();
    }
  
    System.out.print("How many seat you are going to book: ");
  int seat=se.nextInt();
    System.out.println("Where you want to have seat ");
    while(seat!=0){
      System.out.print("Enter row: ");
    int n=se.nextInt();
      System.out.print("Enter column: ");
    int m=se.nextInt();
    arr[n][m]=1;
    
    seat--;
    }
    System.out.println("**finally these are the booked seats for Coolie**");
    for(int i=0;i<5;i++){
        for(int j=0;j<5;j++){
            System.out.print(arr[i][j]+" ");
        }
        System.out.println();
    }
    }
    
    
}