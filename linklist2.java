public class linklist2{
    public static class node{
        int data;
        node next;
        public node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static node head;
    
    public static boolean cycle(){
        node slow = head;
        node fast = head;
        while (fast != null && fast.next != null) { 
            slow = slow.next;//+1
            fast = fast.next.next;//+2
            if (slow== fast) {
                return true;
                
            }

            
        }
        return false;
    }
    public static void removecycle(){
        node slow = head;
        node fast = head;
boolean cycle = false;
while (fast!= null && fast.next!= null) { 
    slow = slow.next;
fast = fast.next.next;
if (slow==fast) {
    cycle = true;
    break;
    
}}
if (cycle==false) {
    return;
    
}
slow = head;
node prev = null ;//last node
while (slow!= fast) { 
    prev = fast;
    slow = slow.next;
    fast = fast.next;
}
    if(prev != null){
        prev.next=null;
    }


    }
    public static void zigzag(){
        //find mid
        node slow = head;
        node fast = head.next;
        while (fast!= null && fast.next!=null) { 
            slow = slow.next;
            fast = fast.next.next;
            
        }
        node mid = slow;
        //reverse a 2nd half
        node curr = mid.next;
        mid.next = null;
        node prev = null;
        node next;
        while (curr!=null) { 
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

            
        }
        node lift = head;
        node right = prev;
        node nextl,nextr;
        //zig zag//
        while (lift != null && right != null) {
            nextl  = lift.next;
            lift.next= right;
            nextr= right.next;
            right.next= nextl;

            lift = nextl;
            right= nextr;

            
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
    
    public static void addlast(int data){
        node newnode = new node(data);
        if(head == null){
            head = newnode;
            return;
        }
        node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newnode;
    }
    // for cycle /lop //
        
    // public static void main(String[] args) {
    //     head = new node(1);
    //     node temp  = new node(2);
    //     head.next = temp;
    //     head.next.next = new node(3);
    //     head.next.next.next = temp;
    //     System.out.println(cycle());
    //     removecycle();
    //     System.out.println(cycle());
public static void main(String[] args) {
    addlast(1);
    addlast(2);
    addlast(4);
    addlast(5);
    addlast(6);
    print();
    zigzag();
    print();
    
}
    }
