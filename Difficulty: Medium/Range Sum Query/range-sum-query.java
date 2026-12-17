class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] queries) {
        // cod here
        
        ArrayList<Integer> list = new ArrayList<>();
        
        int prefixSum[] = new int[arr.length];
        prefixSum[0] = arr[0];
        for(int i = 1 ; i<arr.length ; i++){
            prefixSum[i] = prefixSum[i-1]+arr[i];
        }
        
        for(int a[] : queries){
            if(a[0]-2<0){
                list.add(prefixSum[a[1]-1]);
            }else{
                list.add(prefixSum[a[1]-1]-prefixSum[a[0]-2]);
            }
        }
        
        return list;
    }
}