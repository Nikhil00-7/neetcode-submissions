class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;

        for(int num : piles){
            high = Math.max(high ,num);
        }

        int ans =-1;
        while(low <= high ){
            int mid = low + (high -low)/2;

            if(isPossible(piles , mid , h)){
             ans = mid ;
             high = mid -1;
            }else{
                low = mid+1;
            }
        }
        return ans ;
    }

private boolean isPossible(int []arr ,int mid ,int h){
long count = 0;

    for(int i =0; i< arr.length; i++){
        count += arr[i]/mid;

        if(arr[i] % mid  != 0){
            count ++;
        }
    }

      if(count > h){
            return false;
        }

        return true;
}
}
