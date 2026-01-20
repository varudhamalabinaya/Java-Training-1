class Node{
    int data;
    Node next;
    Node prev;
    Node(int value){
        this.data=value;
        this.next=null;
        this.prev=null;
    }}
class doublylinkedlist {
    Node head;
//insert
    public void insert(int value) {
        Node newnode = new Node(value);

        if (head == null) {
            //System.out.println("There is no element!!");
            head=newnode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newnode;
        newnode.prev = temp;
    }
//search
    public void search(int value1) {
        int position = 1;
        Node temp = head;
        while (temp != null) {
            if (temp.data == value1) {
                System.out.println("the value is found at " + position);
                return;
            }
            temp = temp.next;
            position++;


        }
    }
//display
    public void display() {
        Node temp = head;
        if (temp == null) {
            System.out.print("There is no data");
        }
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }
//deleting
    public void delete(int value2) {

        if (head == null) {
            System.out.println("There is not value!!!");
            return;
        }  Node temp = head;
        if (temp.data == value2) {
            head = temp.next;
            temp.prev=null;
            return;
        }
        while (temp != null && temp.data != value2) {
            temp=temp.next;

        }if(temp==null) {
            System.out.println("there is no value");
        }


            if(temp.next!=null)  temp.next.prev = temp.prev;
            if(temp.prev!=null)temp.prev.next = temp.next;
            return;

            }
        }
class doublylinkedlistmain {
    public static void main(String[] args) {
        doublylinkedlist ls = new doublylinkedlist();
        ls.insert(4);
        ls.insert(5);
        ls.insert(6);
        ls.display();
        ls.search(6);
        ls.display();
        ls.delete(6);
        System.out.println("After deleting!!");
        ls.display();


    }

}
