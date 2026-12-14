class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] dp= new int[target+1];
        dp[0]=1;
        for(int sum =1 ;sum<=target; sum++){
            for (int x : nums) {

                if (x <= sum) {

                    dp[sum] += dp[sum - x];

                }
            }
        }
        return dp[target];
    }
}