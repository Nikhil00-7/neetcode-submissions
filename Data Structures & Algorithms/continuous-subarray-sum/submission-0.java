class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {

      Map<Integer , Integer> map = new HashMap<>();
    
      map.put(0 , -1);   
      int prefixSum = 0;

      for(int i =0; i< nums.length ; i++){
         
         prefixSum +=nums[i];
         int reminder = prefixSum % k;

         if(map.containsKey(reminder)){
            int previousIndex = map.get(reminder);
             
             if(i - previousIndex >= 2){
                return true;
             }
         }else{
            map.put(reminder , i);
         }
      }

      return false;
    }
}