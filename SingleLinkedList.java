
class Node{
    int data;
    Node next;
    Node (int value){
        this.data=value;
        this.next=null;

    }
}//to insert
class SinglyLinkedList{
    Node head;
    public void insert(int value){
        Node newNode=new Node(value);
        if(head==null){
            head=newNode;
            return;

        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;

        return;
    }//to search
    public void search(int value1){
        int position=1;
        Node temp=head;
        while(temp!=null){
            if(temp.data==value1){
                System.out.println("the value is found at"+position);
                return;
            }
                temp=temp.next;
                position++;


        }
    }
    public void display(){
        Node temp=head;
        if(temp==null){
            System.out.print("There is no data");
        }
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
    }
//delete
    public void delete(int value2){
        Node temp=head;
        if(temp==null){
            System.out.println("There is not value!!!");
            return;
        }
        if(head.data==value2){
            head=head.next;
            return;

        }
        while(temp!=null&&temp.next.data==value2){
            temp.next=temp.next.next;
              return;
        }
        temp=temp.next;
    }

}
class SingleLinkedList{
    public static void main(String[] args) {
        SinglyLinkedList ls=new SinglyLinkedList();
        ls.insert(7);
        ls.insert(89);
        ls.insert(67);
        ls.insert(45);
        ls.insert(21);
        System.out.println(ls);
        ls.search(4);
        System.out.println(ls);
        ls.display();
        ls.delete(89);
        System.out.println("After deleting");
        ls.display();
    }}