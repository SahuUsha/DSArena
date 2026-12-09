class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxLen = 0;
        int sum = 0;
        
        for(int i = 0 ; i<arr.length ; i++){
            
            sum +=arr[i];
            
            if(sum==k){
                maxLen = i+1;
            }
            
            if(map.containsKey(sum-k)){
                int len = i - map.get(sum-k);
                
                maxLen = Math.max(maxLen,len);
                
                
            }
            
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        
        return maxLen;
    }
    
}
