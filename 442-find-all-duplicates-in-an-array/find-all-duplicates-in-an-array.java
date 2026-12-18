class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int num : nums){
            if(!set.contains(num)) set.add(num);
            else ans.add(num);
        }
        return ans;
    }
}