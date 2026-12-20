/* Structure of linked list Node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node inPlace(Node root) {
        // code Here
        
        Node first2 = root;
        Node second2 = root;
        Node prev =null;
        
        while(second2!=null && second2.next!=null){
       
            first2 =first2.next;
            second2 = second2.next.next;
        }
        
        // System.out.println(first2.data);
        // return first2;
        Node shalf = first2.next;
        first2.next=null;
        
        
        
        Node temp = shalf;
        
        while(shalf!=null){
            
            Node next= shalf.next;
            shalf.next = prev;
            prev = shalf;
            
           shalf = next;
            
        }
        
        shalf = prev;
        
        Node first = root;
      
        
        while(first!=null && shalf!=null){
            
            Node next1 = first.next;
            Node next2 = shalf.next;
            
            first.next = shalf;
            shalf.next = next1;
            
            first = next1;
            shalf = next2;
            
        }
        
        return root;
        
    }
}