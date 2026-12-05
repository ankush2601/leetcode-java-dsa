class Solution {
    public int minimizeSum(int[] nums) {
        int n = nums.length; 
        Arrays.sort(nums);
        //we can change two elements

        //1:
        //i:make nums[0] = nums[2]
        //ii:nums[1] = nums[2]
        int n1 = Math.abs(nums[n-1] - nums[2]); 

        //2:
        //i:nums[n-1] = nums[n-3] 
        //ii:nums[n-2] = nums[n-3]
        int n2 = Math.abs(nums[n-3] - nums[0]);

        //3:
        //i:  nums[n-1] = nums[n-2] 
        //ii: nums[0] = nums[1]
        int n3 = Math.abs(nums[n-2] - nums[1]);

        return Math.min(n1,Math.min(n2,n3));
    }
}