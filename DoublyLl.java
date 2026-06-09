public class DoublyLl {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.insertEnd(100);
        dll.insertEnd(200);
        dll.insertEnd(300);
        dll.insertEnd(350);
        dll.insertStart(450);
        dll.insertEnd(550);
        dll.insertStart(650);
        dll.insertStart(700);
        dll.insertStart(750);
        dll.traversalfor();
        dll.traversalback();
        dll.insertAtPos(500,2);
        dll.removeF();
        dll.removeL();
        dll.removeAtPos(4);
        dll.traversalfor();
        dll.traversalback();
    }
}
class Node1{
    int data;
    Node1 prev;
    Node1 next;
    Node1 (int data){
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
class DoublyLinkedList{
    Node1 head = null;
    Node1 tail = null;
    void insertEnd(int data){
        Node1 newNode = new Node1(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }
    void insertStart(int data){
        Node1 newNode = new Node1(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    void traversalfor(){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }
        Node1 temp = head;
        while(temp != null){
            System.out.print(temp.data+"=> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    void traversalback(){
        if(head==null){
            System.out.println("List is Empty");
            return;
        }
        Node1 temp = tail;
        while(temp!=null)
        {
            System.out.print(temp.data+"=> ");
            temp=temp.prev;
        }
        System.out.println("null");
    }
     void insertAtPos(int data,int pos){
        if(pos==1){
            insertStart(data);
            return;
        }
        Node1 temp=head;
        for(int i=1;i<pos-1;i++)
        {
            temp=temp.next;
        }
        if(temp==null){
            System.out.println("Invalid Position");
        }
        if(temp.next==null){
            insertEnd(data);
            return;
        }
        Node1 newNode = new Node1(data);
        newNode.next=temp.next;
        newNode.prev=temp;
        temp.next=newNode;
        temp.next.next.prev=newNode;
     }
    void removeF(){
        if(head==null){
            System.out.println("List Empty");
        }
        if(head.next==null)
        {
            head=null;
            tail=null;
            return;
        }
        Node1 temp=head;
        head=head.next;
        head.prev=null;
    }
        void removeL(){
        if(head==null){
            System.out.println("List Empty");
        }
        if(head.next==null)
        {
            head=null;
            tail=null;
            return;
        }
        Node1 temp=head;
        while(temp.next!=tail)
        {
            temp=temp.next;
        }
        temp.next=null;
        tail=temp;
    }
    void removeAtPos(int pos)
    {
        if(head==null)
        {
            System.out.println("List Empty");
        }
        if(pos==1)
        {
            removeF();
            return;
        }
        Node1 temp=head;
        for(int i=0;i<pos-1 && temp!=null;i++)
        {
            temp=temp.next;
        }
        if(temp==null||temp.next==null){
            System.out.println("Invalid Position");
        }
        if(temp.next==tail){
        tail=temp;
        }
        temp.next=temp.next.next;
        temp.prev=temp.prev.prev;
    }
}
