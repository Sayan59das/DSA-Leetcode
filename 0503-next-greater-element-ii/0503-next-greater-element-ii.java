class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] arr = new int[nums.length];
        Stack<Integer> st = new Stack<>();
        int j = 0;
        for(int i = nums.length*2-1; i >= 0; i--){
            if(st.empty()){
                arr[i % nums.length] = -1;
                st.push(nums[i%nums.length]);
            }
            else{
                if(!st.empty() && st.peek() <= nums[i % nums.length]){
                    while(!st.empty() && st.peek() <= nums[i % nums.length]){
                        st.pop();
                    }
                }
                if(st.empty()){
                    arr[i % nums.length] = -1;
                    st.push(nums[i%nums.length]);
                }
                else if(!st.empty() && st.peek() >= nums[i % nums.length]){
                    arr[i % nums.length] = st.peek();
                    st.push(nums[i%nums.length]);
                }   
                
            }
        }

        return arr;
    }
}