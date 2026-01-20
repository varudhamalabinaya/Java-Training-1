public class linerSearch {
    public static void main(String []args){
        int[]arr={10,20,30,40};
        int key=30;
        boolean b=false;
        int position=1;
        // for(int i=0;i<arr.length;i++){
        //     b=true;
        //     break;
            
        // }
        for(int n:arr){
            if(n==key){
                b=true;
                break;
            } 
        }
        position++;
        if(!b)
        System.out.println("not found");
        else
        System.out.println("found");
        System.out.println("position is :"+position);
    }
}
