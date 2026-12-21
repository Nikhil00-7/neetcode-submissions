class Solution {
    public int numDecodings(String s) {
        int [] dp = new int[s.length()];
        Arrays.fill(dp , -1);
        return  helper(0 , s , dp);
    }

    int helper(int index ,String s , int []dp){
        if(index == s.length()){
            return 1;
        }
        if(dp[index] != -1){
            return dp[index];
        }
        int one  = s.charAt(index) - '0';
        int way= 0;

        if(one >= 1 && one <= 9){
         way += helper(index+1 , s , dp);
        }

        if(index +1 < s.length()){
            int two = Integer.parseInt((s.substring(index , index+2)));

            if(two >= 10 && two <= 26){
                way += helper(index +2 , s , dp);
            }
        }

        return dp[index] =  way;
    }
}
