class Solution {
    public int smallestEvenMultiple(int n) {
        
        int i =2;
        int num = n;

        while(true){

            if(num%n==0 && num%2==0){
                return num;
            }

            num = n*i ;
            
        }

    }
}