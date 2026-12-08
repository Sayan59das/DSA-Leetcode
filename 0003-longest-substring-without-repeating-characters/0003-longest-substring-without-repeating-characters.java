class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 0){
            return 0;
        }

        int i = 0;
        int j = i+1;
        int count = 1;
        int total = 1;

        while(i < s.length() && j < s.length()){
            int k = s.indexOf(s.charAt(j), i);
            if(j==k){
                count+=1;
                j++;

            }
            else if(j>k){
                total = Math.max(count, total);
                i = k+1;
                count = j-i+1;
                j++;
            }
        }

        return Math.max(count, total);

        
    }
}