class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        
        int currMaxSum= 0;
        int currMinSum = 0;

        int maxSum = nums[0];
        int minSum = nums[0];

        int totalSum = 0;

        for(int i =0; i< nums.length ; i ++){

            currMaxSum = Math.max(nums[i] , currMaxSum+ nums[i]);
            maxSum = Math.max(maxSum , currMaxSum);

            currMinSum = Math.min(nums[i] , currMinSum + nums[i]);
            minSum = Math.min(minSum , currMinSum);

            totalSum += nums[i];
        }

        if(maxSum < 0){
            return maxSum;
        }

        return Math.max(maxSum , totalSum - minSum);
    }
}