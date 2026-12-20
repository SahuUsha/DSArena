/* Structure of a Binary Search Tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    public int inOrderSuccessor(Node root, Node k) {
        // code herk
        
        ArrayList<Integer> list = new ArrayList<>();
        
        inOrder(root,k,list);
        
        for(int i=0;i<list.size();i++){
            if(list.get(i)==k.data){
                return  (i+1<list.size())?list.get(i+1):-1;
            }
        }
        
        return -1;

    }
    public void inOrder(Node root, Node k, ArrayList<Integer> list){
        
        if(root==null) return;
        
         inOrder(root.left,k,list);
        list.add(root.data);
        inOrder(root.right,k,list);
        
    }
}