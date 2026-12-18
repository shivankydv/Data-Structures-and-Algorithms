class Solution {
    public int missingNumber(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for(int num : nums){
            sum += num;
        }
        long original = (long)n*(n+1)/2;
        long ans = original-sum;
        return (int) ans;
    }
}