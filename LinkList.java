

public class LinkList{
    public static class node{
        int data;
         node next;
         public node(int data){
            this.data = data;
            this.next = null;
         }

    }
    public static node head;
    public static node tail;
    public static void addfirst(int data){
        node newnode = new node(data);
        newnode.next= head;
        head= newnode;
        if (tail == null) {
            tail = newnode;
        }


    }
    public static void print()
    {
        if (head == null) {
            System.out.println("khali ha ");
           return; 
        }
        node temp = head;
        while (temp != null) { 
            System.out.print(temp.data+ " ");
            temp = temp.next;
            
        }
        System.out.println("");
    }
    public static void reverse() {
        // Save old head to update tail after reversal
        node oldHead = head;
        node prev = null;
        node curr = head;
        node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
        tail = oldHead;

    }
    public static void main(String[] args) {
        LinkList.print();
        
        LinkList.addfirst(1);
        LinkList.print();
        LinkList.addfirst(2);
        LinkList.print();
        LinkList.addfirst(3);
        LinkList.print();
        LinkList.addfirst(4);
        LinkList.print();
        LinkList.reverse();
        LinkList.print();
        
    }

}