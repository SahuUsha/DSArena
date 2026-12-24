class Solution {
    public static int[] productExceptSelf(int nums[]) {
        // code here
        boolean isZero =false;
                int zerocnt=0;
                int product =1;
                int []ans = new int[nums.length];

                for(int i =0 ;i<nums.length;i++){
                    if(nums[i]==0){
                        isZero=true;
                         zerocnt++;
                    }
                    else{
                        product *=nums[i];
                    }
                }

                for(int  i =0;i<nums.length ;i++){

                    if(isZero && nums[i]==0 &&  zerocnt==1){
                       ans[i] = product;
                    }else if(isZero && nums[i]==0 &&  zerocnt>1 || isZero){
                        ans[i] =0;
                    }
                    else{
                         ans[i]  = product/nums[i];

                    }
                }

              return ans;
    }
}
