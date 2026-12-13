class Solution {
    public int subarraySum(int[] nums, int k) {
        int[] pre = new int[nums.length];
        pre[0] = nums[0];

        for(int i = 1; i < nums.length; i++){
            pre[i] = pre[i-1]+nums[i];
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for(int j = 0; j < pre.length; j++){
            if(pre[j] == k){
                count+=1;
            }
            int val = pre[j] - k;
            if(map.containsKey(val)){
                count+=map.get(val);
            }
            if(map.containsKey(pre[j])){
                map.put(pre[j], map.get(pre[j])+1);
            }
            else{
                map.put(pre[j], 1);
            }
        }
        return count;
        
    }
}