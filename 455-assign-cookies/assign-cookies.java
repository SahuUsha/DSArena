class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        
       int count = 0;
       int gchild = 0;
       int schild = 0 ;

       while( gchild<g.length && schild<s.length){

        if(g[gchild]<=s[schild]){
            count++;
            gchild++;
            schild++;
        }else{
            schild++;
        }
        
       }

    return count;
    }
}