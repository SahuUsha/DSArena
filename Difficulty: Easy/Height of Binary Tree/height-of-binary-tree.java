/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}*/

class Solution {
    public int height(Node root) {
        // code here
        
        Queue<Node> queue = new LinkedList<>();
        
      queue.add(root);
      int height = 0;
      
      
      while(!queue.isEmpty()){
          
          int size = queue.size();
         
          
          for(int i = 0 ; i<size ;i++){
               Node p = queue.poll();
               
               if(p.left!=null){
                   queue.add(p.left);
               }
               
                if(p.right!=null){
                  queue.add(p.right);
               }
              
          }
          height++;
      }
      return height-1;
        
    }
}