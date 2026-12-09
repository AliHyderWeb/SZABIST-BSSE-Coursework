 class Dl{
    class node{
        int data;
        node next;
        node prev;

         
        node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    node head =null;
    node tail=null;

    void display(){
        node temp =head;
        while(temp!=null){
            System.out.print(temp.data+"<->");
            temp=temp.next;
        }
    }
    void deleteAtLast(){
        if(head==null){
            System.out.println("linklist is empty");
        }
        else if(head==tail){  
            tail=null;
            head=null;
        }
        else{
            tail=tail.prev;
            tail.next=null;
        }
    }


    void deleteAtfirst(){

      if(head==null){
          System.out.println("linklist is empty");
      }
      else if(head==tail){  
          tail=null;
          head=null;
      }
      else{
        head=head.next;
        head.prev=null;
    }}


    void InsertAtLast(int data){
        node newnode = new node(data);

        if(head ==null){
            head=newnode;
            tail=newnode;
        }else{
            newnode.prev=tail;
            tail.next=newnode;
            tail=newnode;
        }
    }

    void insertAtHead(int data){
        node newnode = new node(data);

        if(head ==null){
            head=newnode;
            tail=newnode;
        }
        else{
        newnode.next=head;
        head.prev=newnode;
        head=newnode;
    }}
}
public class Main {
    public static void main(String[] args) {

        Dl d1=new Dl();
        d1.InsertAtLast(4000);
        d1.InsertAtLast(800);
        d1.insertAtHead(5000);
        d1.display();

    }
}   
