class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int []str1 = new int [26];
        int []str2 = new int [26];

        for(int i =0; i< s1.length(); i++){
            str1[s1.charAt(i)- 'a']++;
        }

        int left= 0;
        int right =0;

        while(right < s2.length()){
            str2[s2.charAt(right) - 'a']++;

            while(right - left+1 > s1.length()){
                str2[s2.charAt(left)- 'a']--;
                left++; 
            }

            if(isMatch(str1 , str2)){
                return true;
            }

            right++;
        }

        return false;
    }

    static boolean isMatch(int []a ,int []b){
        for(int i =0 ; i< 26 ; i++){
            if(a[i]!= b[i]){
                return false;
            }
        }
        return true;
    }
}
