class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int low =  firstOccurance(nums,target);
        int high = lastOccurance(nums,target);

        return new int[]{low,high};
    }

    public int firstOccurance(int []arr , int target){

        int low =0;
        int high = arr.length-1;
        int ans =-1;

        while(low<=high){

            int mid = (low+high)/2;

            if(arr[mid]==target){
                ans = mid;
                high = mid-1;
            }

            if(arr[mid]<target){
                low = mid+1;
            }else{
                high = mid -1;
            }
        }

        return ans;

    }
     public int lastOccurance(int []arr , int target){

        int low =0;
        int high = arr.length-1;
        int ans =-1;

        while(low<=high){

            int mid = (low+high)/2;

            if(arr[mid]==target){
                ans = mid;
                low = mid+1;
            }

            if(arr[mid]>target){
                high = mid -1;
                
            }else{
                low = mid+1;
            }
        }

        return ans;

    }


}