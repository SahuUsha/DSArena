class Solution {
    public void rotateArr(int arr[], int d) {
        // code here
        if(arr.length == 0) return;

        d = d % arr.length;

        
        int []temp = new int[d];
        
        for(int i =0 ;i<d ;i++){
            temp[i] = arr[i];
        }
        
        for(int i = d;i<arr.length ;i++){
            arr[i-d]= arr[i];
        }
        int lastidx = arr.length - d;
        int idx=0;
        for(int i =lastidx ;i<arr.length ;i++){
            arr[i] = temp[idx++];
            
        }
        
    }
}