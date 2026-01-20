import java.util.Scanner;
class arraypractice3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n=sc.nextInt();
        int []arr=new int[n];
        int result=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("This is the array:");
        for(int i=0;i<n;i++){
            
            System.out.print(arr[i]+" ");
        }
        System.out.println();
       // int maximum=Math.max(arr);
        int max=arr[0];
        int min=arr[0];
        for( int i=0;i<n;i++){
            if(max<arr[i]){
                max=arr[i];
            }
        }
        System.out.println("Maximum:"+max);
        int secondmax=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<max&&arr[i]>secondmax){
                secondmax=arr[i];
            }
        }
        System.out.println("****This is the Second Maximum****");
        System.out.print(secondmax);
        
        
    }
}