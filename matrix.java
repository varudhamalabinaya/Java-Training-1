import java.util.Scanner;
class matrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [][]arr=new int[4][4];
        int [][]arr1=new int[4][4];
        int [][]sum=new int[4][4];
        System.out.print("Enter the elements: ");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
            arr[i][j]=sc.nextInt();
        }}
        
        System.out.print("Enter the elements: ");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
            arr1[i][j]=sc.nextInt();
        }}
        
        System.out.println("**This is the matrix : 1**\n");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(arr[i][j]+ " ");
            }
             System.out.println();
        }
        
         System.out.println("**This is the matrix : 2**\n");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(arr1[i][j]+ " ");
            }
             System.out.println();
        }
        
        
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                sum[i][j]=arr[i][j]+arr1[i][j];
            }
        }
        
        
         System.out.println("**Sum of Matrix 1 and Matrix 2**\n");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(sum[i][j]+ " ");
            }
             System.out.println();
        }
        
    
        int dia =0;
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
               if(i==j){
                   dia+=arr[i][j];
               }
            }
        }
        System.out.println("Sum :" +dia);
    }
}