class Solution {
    public int minDeletions(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for(int i = 0 ;i<s.length() ;i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1);
        }

        int cnt = 0;

        for(Map.Entry<Character,Integer> mp : map.entrySet()){
            int val = mp.getValue();
           
            while(set.contains(val) && val!=0){
                cnt++;
                val =val-1;
            }
             set.add(val);
        
              
        }


        return cnt;
    }
}