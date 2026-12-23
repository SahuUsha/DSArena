class Solution {
    static boolean canAttend(int[][] arr) {
        // code here
        
        Arrays.sort(arr,(a,b)->Integer.compare(a[0],b[0]));
        
        for(int i =1 ;i<arr.length;i++){
           
           if(arr[i-1][1]>arr[i][0]){
               return false;
           }
        }
        
        return true;
        
    }
}