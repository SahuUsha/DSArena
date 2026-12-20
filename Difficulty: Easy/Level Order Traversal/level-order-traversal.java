/* Structure of Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    // Constructor
    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    public ArrayList<Integer> levelOrder(Node root) {
        
        ArrayList<Integer> list = new ArrayList<>();

        Queue<Node> queue = new LinkedList<>();

      queue.add(root);
      


      while(!queue.isEmpty()){

          int size = queue.size();


          for(int i = 0 ; i<size ;i++){
               Node p = queue.poll();
               list.add(p.data);

               if(p.left!=null){
                   queue.add(p.left);
               }

                if(p.right!=null){
                  queue.add(p.right);
               }

          }
          
      }
      return list;

    
    }
}