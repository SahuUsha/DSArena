class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        
        ArrayList<Integer> list = new ArrayList<>();
        Stack<Integer> st  = new Stack<>();
        
        for(int i = arr.length-1 ; i>=0 ;i--){
            
            if(st.isEmpty()){
                list.add(-1);
                st.push(arr[i]);
            }else{
                
                while( !st.isEmpty() && st.peek()<=arr[i]){
                    st.pop();
                }
                
                if(st.isEmpty()){
                     list.add(-1);
                  st.push(arr[i]);
                }else if(st.peek()>arr[i]){
                    list.add(st.peek());
                    st.push(arr[i]);
                }
                
            }
        }
        Collections.reverse(list);
        
        return list;
    }
}