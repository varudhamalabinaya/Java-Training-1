public class bubble {
    public static void main(String[] args) {
        int arr[]={5,4,3,2};
        int key=3;
       int  low=0;
        int high=arr.length-1;
        int index=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==key){
                index=mid;
                break;
            }else if(arr[mid]<key){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        if(index==-1){
            System.out.println("not found");
    }
}
}
