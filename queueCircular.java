class Node{
    int data;
    Node front;
    Node rear;
    Node next;

    Node(int value){
        this.data=value;
        this.front=null;
        this.rear=null;
        this.next=null;
    }
}
class queue{
    Node front;
    Node rear;
    public void enqueue(int value){
        Node newnode = new Node(value);
        if(rear==null){
            rear=newnode;
            rear.next=rear;
        }else{
            rear.next=newnode.next;
        rear.next=newnode;
        rear=newnode;
       // newnode.next=front;
        return;
        }
    }
    public void dequeue(){
        if(front==null){
            System.out.println("empty");
        }
       if(front==rear){
           rear=null;
       }

    }
    public void display(){
        if(front ==null){
            System.out.println("list is empty");
            return;
        }
        Node temp=front;
        while(temp!=front){
            System.out.println(temp.data+"");
            temp=temp.next;
        }
    }
}
public class queueCircular{
    public static void main(String[]args){
        queue q= new queue();
        q.enqueue(3);
        q.enqueue(8);
        q.enqueue(4);
        q.display();
//        q.dequeue();
//        q.display();
    }
}