class Solution {
    public void sort012(int[] arr) {
        // code here
        int zeroCount = 0;
        int oneCount = 0;
        int twoCount = 0;
        
        for(int i = 0 ; i<arr.length ; i++){
            if(arr[i]==0){
                zeroCount++;
            }else if(arr[i]==1){
                oneCount++;
            }else if(arr[i]==2){
                twoCount++;
            }
        }
        
        for(int i=0;i<zeroCount;i++){
            arr[i]=0;
        }
        
        for(int i=zeroCount;i<oneCount+zeroCount;i++){
            arr[i]=1;
        }
        
        for(int i=oneCount+zeroCount;i<oneCount+zeroCount+twoCount;i++){
            arr[i]=2;
        }
        
    }
}