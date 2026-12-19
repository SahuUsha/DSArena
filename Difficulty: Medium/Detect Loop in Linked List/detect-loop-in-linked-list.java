/* Linked List Node Structure
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public boolean detectLoop(Node head) {
        // code here
        if(head==null) return false;
        
        if(head.next==null) return false;
        
        Node first = head;
        if(head.next.next==null) return false;
         Node second = head.next.next;
        
        while(second.next!=null && first!=null){
            
            if(first==second) return true;
            
            first = first.next;
             second = second.next.next;
             
             if(second==null) return false;
            
        }
        
        return false;
        
    }
}