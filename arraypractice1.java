import java.util.Scanner;
class arraypractice1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n=sc.nextInt();
        int []arr=new int[n];
        int result=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
        for(int i=0;i<n;i++){
             result=result+arr[i];
        }System.out.println("the sum is :"+ result);
        
    }
}
