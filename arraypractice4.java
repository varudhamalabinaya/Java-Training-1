import java.util.Scanner;
class arraypractice4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [][]arr=new int[4][4];
        int result=0;
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                
            
            arr[i][j]=sc.nextInt();
        }}
        System.out.println("This is the array:");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
            
            System.out.print(arr[i][j]+" ");
        }}
        System.out.println();
       // int result=0;
    for(int i=0;i<4;i++){
        for(int j=0;j<4;j++){
            result=result+arr[i][j];
        }
    }System.out.println(result);
        
        
    }
}