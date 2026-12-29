class Solution {
    public char nonRepeatingChar(String s) {
        // code here
        
        HashMap<Character ,Integer> map =  new LinkedHashMap<>();;
        
        for(int i =0 ; i<s.length() ; i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        
        for(Map.Entry<Character, Integer> mp : map.entrySet()){
            
            // System.out.print(mp.getKey()+" ");
            if(mp.getValue()==1){
                return mp.getKey();
            }
        }
        
        return '$';
    }
}
