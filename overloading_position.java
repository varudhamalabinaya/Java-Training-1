
class overloading_position {
    public static void main(String[] args) {
      
add(4,8.0f);
add(8.0f,3);
    }
    
 static void add(int a, float b){
    System.out.println("Add in integer: "+(a+b));
}
 static void add(float a , int b){
    System.out.println("Add in float :"+(a+b));
}}

