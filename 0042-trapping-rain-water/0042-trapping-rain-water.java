class Solution {
    public int trap(int[] height) {
        int[] prefix = new int[height.length];
        int[] suffix = new int[height.length];
        prefix[0] = height[0];
        for(int i = 1; i<height.length; i++){
            prefix[i] = Math.max(prefix[i-1], height[i]);
        }
        suffix[height.length-1] = height[height.length-1];

        for(int i =height.length-2; i>= 0; i-- ){
            suffix[i] = Math.max(suffix[i+1], height[i]);
        }
        int total = 0;
        for(int i = 0; i < height.length; i++){
            int leftmax = prefix[i];
            int rigthmax = suffix[i];
            if(height[i] < leftmax && height[i] < rigthmax){
                total +=Math.min(leftmax, rigthmax)-height[i];
            }
        }

        return total;

        
    }
}