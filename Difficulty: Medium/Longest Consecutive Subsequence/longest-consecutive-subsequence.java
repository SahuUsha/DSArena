class Solution {
    public int longestConsecutive(int[] arr) {
        // code here
        
        
        HashSet<Integer> set  = new HashSet<>();
        
        for(int i = 0  ; i<arr.length ; i++){
            set.add(arr[i]);
        }
        
        int maxcount = 0;
        
        for(int num : set){
            
            if(!set.contains(num-1)){
                int countnum = num;
                int count =1;
                
                while(set.contains(countnum+1)){
                    countnum++;
                    count++;
                }
                
                maxcount = Math.max(maxcount,count);
            }
        }
        
        return maxcount;
    }
}