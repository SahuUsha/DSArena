/*Structure of binary tree Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
};*/

class Solution {
    public int diameter(Node root) {
        // code here
        int []max = new int[1];
        
        
        diameter(root,max);
        
        return max[0];
        
    }
    
    public int diameter(Node root,int[] max){
        
        if(root==null) return 0;
        
        int left = diameter(root.left,max);
        int right = diameter(root.right,max);
        
        max[0] = Math.max(max[0],left+right);
        
        return 1 + Math.max(left,right);
    }
}