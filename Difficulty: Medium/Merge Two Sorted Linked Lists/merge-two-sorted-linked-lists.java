/*  Structure of Linked List Node
class Node
{
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
} */

class Solution {
    Node sortedMerge(Node head1, Node head2) {
        // code here
        
        
         if(head2==null) return head1;
         
         
         if(head1==null) return head2;
         
         
         Node temp1 = head1;
         Node temp2 = head2;
         
         
         Node dummy = new Node(-1);
         Node tail = dummy;
         
        
         
         while(temp1!=null && temp2!=null){
             
             
             
             if(temp1.data>temp2.data){
                 tail.next = temp2;
                 
                 temp2=temp2.next;
             }else{
                  tail.next = temp1;
                 temp1=temp1.next;
             }
             
             tail = tail.next;
         }
         
         if(temp2==null && temp1!=null){
             tail.next = temp1;
         }
         
         if(temp1==null && temp2!=null){
             tail.next = temp2;
         }
         
         return dummy.next;

    }
}