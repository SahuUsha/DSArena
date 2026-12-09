class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        // code here
        
        
        HashMap<Integer,Integer> map  = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int  i = 0  ; i <arr.length ; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }
        
        
        for(Map.Entry en : map.entrySet()){
            
            if((int)en.getValue()>arr.length/3){
                list.add((int)en.getKey());
            }
            
        }
        
        Collections.sort(list);
        
        return list;
    }
}