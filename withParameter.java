import java.util.*; 
class withParameter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b=10;
        int v=87;
        int s=34;
        int answer =add(b,v);
        System.out.print(answer);
    }
    static int  add(int b,int v){
        return b+v;
    }
    
}
//with parameter and without return type