/* Structure of a Linked List node
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node intersectPoint(Node head1, Node head2) {
        // code here
        
        if(head1==null ) return head1;
        if(head2==null) return head2;
        
        
        Node first = head1;
        Node second = head2;
        
        while(first!=second){
            
            if(first==null){
                first = head2;
            }
            
            if(second==null){
                second = head1;
            }
            
            first = first.next;
            
            second = second.next;
        }
        
        return first;
        
    }
}