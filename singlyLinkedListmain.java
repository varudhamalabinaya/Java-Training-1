
class Node{
    int data;
    Node next;
    Node (int value){
        this.data=value;
        this.next=null;

    }
}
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
    }



}
class SinglyLinkedListmain{
    public static void main(String[] args) {
        SinglyLinkedList ls=new SinglyLinkedList();
        ls.insert(7);
        ls.insert(89);
        System.out.println(ls);
    }}