class Solution {
    public int firstMissingPositive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int x : nums){
            set.add(x);
        }

        long max = Long.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] > max){
                max = nums[i];
            }
        }

        int number = 1;

        for(int i = 1; i <= max + 1; i++){
            if(!set.contains(i)){
                number = i;
                break;
            }
            set.add(i);
        }

        return number;
    }
}