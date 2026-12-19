/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    int getMiddle(Node head) {
        // code here
        
        if(head==null ) return 0;
        
        Node first = head;
        Node second = head;
        
        while(second!=null && second.next!=null ){
            
            first= first.next;
            second = second.next.next;
            
               
             }
             
        return first.data;
        
        
      
    }
}