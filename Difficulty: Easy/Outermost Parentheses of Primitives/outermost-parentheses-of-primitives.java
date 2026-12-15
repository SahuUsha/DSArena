class Solution {
    public String removeOuter(String s) {
        // code here
        
        Stack<Character> st = new Stack<>();
        
        StringBuilder str = new StringBuilder();
        
        for(int i =0;i<s.length();i++){
            
            char  ch = s.charAt(i);
            if(st.isEmpty() && ch=='('){
                st.push(ch);
            }
            else if(ch=='(' && st.size()>=1){
                st.push('(');
                str.append('(');
            }
            else if(ch==')'){
                if(st.size()>1){
                    st.pop();
                    str.append(")");
                }else if(st.size()==1){
                    st.pop();
                }
            }
        }
        
        return str.toString();
        
    }
}