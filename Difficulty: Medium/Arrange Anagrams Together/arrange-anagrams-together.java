class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        // code here
        
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        
        for(String s : arr){
            
            char []ch = s.toCharArray();
            Arrays.sort(ch);
            
            
            String key = new String(ch);
            
            map.putIfAbsent(key,new ArrayList<>());
            
            map.get(key).add(s);
        }
        
        return new ArrayList<>(map.values());
    }
}