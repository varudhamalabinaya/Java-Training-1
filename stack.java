import java.util.Scanner;
//using array
class StackArray{
    int []stack;
    int top;
    int maxSize;
    StackArray(int size){
        maxSize=size;
        stack=new int[maxSize];
        top=-1;//return the stack is empty
    }
    void push (int  value){
        if(top==maxSize-1){
            System.out.println("The stack is full so we cant push"+value);
            return;
        }
        stack[++top]=value;
       // System.out.println("We pushed the value!! ");

    }
    void pop(int value){
        if(top==-1){
            System.out.println("the stack is empty");
        }
        System.out.println(stack[top--]+"popped from stack");
    }
    void display(){
        if(top==-1){
            System.out.println("Its empty");
        }
        System.out.println("Stack elements ");
        for(int i=0;i<maxSize;i++){
            System.out.println(stack[i]+" ");
        }
        System.out.println();
    }
    void peek(){
        if(top==-1){
            System.out.println("stack is empty");
        }else{
            System.out.println("Top element"+stack[top]);
        }
    }
}
class stack{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size: ");
        int size=sc.nextInt();
        StackArray ls=new StackArray(size);
        ls.push(8);
        ls.push(7);
        ls.push(6);
        ls.push(5);
        ls.display();
        ls.pop(5);
    }
}