class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        check(nums, 0, curr, ans);
        return ans;
    }
    private void check(int[] nums, int idx, List<Integer> curr, List<List<Integer>> ans){
        if(idx==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        check(nums, idx+1, curr, ans);
        curr.remove(curr.size()-1);
        check(nums, idx+1, curr, ans);
    }
}