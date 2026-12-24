class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        int coutZero =0;
        
        for(int i = 0 ; i<arr.length;i++){
            if(arr[i]==0){
                coutZero++;
            }
        }
        
        int idx = 0;
        for(int i=0 ; i<arr.length;i++){
            
            if(arr[i]!=0){
            arr[idx++] = arr[i];
            }
        }
        
        for(int i = idx ; i<arr.length;i++){
            arr[i] = 0;
        }
    }
}