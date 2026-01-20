import java.util.Scanner;
public class election {
    public static void main(String[] args) {
        int TVK=0;
        int DMK=0;
        int ADMK=0;
        int NOTA=0;
        String a;
        
        Scanner sc= new Scanner(System.in);
        
        boolean vote=true;
        while(vote){
             System.out.println("1.TVK,2.DMK,3.ADMK,4.NOTA");
        System.out.print("Enter your choice:");
        int ch=sc.nextInt();
        switch(ch){
            case 1:
                TVK++;
                break;
            case 2:
                DMK++;
                break;
            case 3:
                ADMK++;
                break;
            case 4:
                NOTA++;
                break;
            default:
                System.out.print("Enter correct option:");
        }
        System.out.print("Do you want to vote: ");
        a = sc.next();
        if( a.equalsIgnoreCase("YES")){
            vote=true;
        }else{
            vote=false;
        }
    }System.out.println("TVK:"+TVK);
    System.out.println("ADMK:"+ADMK);
    System.out.println("DMK:"+DMK);
    System.out.println("NOTA:"+NOTA);
    int max1=Math.max(TVK,DMK);
    int max2=Math.max(ADMK,NOTA);
    int MAX=Math.max(max1,max2);
    System.out.println("****Maximum votes****");
    System.out.println(MAX);
    if(MAX==TVK){
        System.out.println("***TVK won***");
    }else if(MAX==ADMK){
        System.out.println("***ADMK***");
    }else if(MAX==DMK){
        System.out.println("***DMK***");
    }else{
        System.out.println("***NOTA won***");
    }

    }
}
