class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, target, new ArrayList<>(), ans, 0);
        return ans;
    }

    public void solve(int[] nums, int target, List<Integer> curr, List<List<Integer>> ans, int index) {
        if(index == nums.length || target < 0) {
            return;
        }
        if(target == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        curr.add(nums[index]);
        solve(nums, target - nums[index], curr, ans, index);

        curr.remove(curr.size()-1);
        solve(nums, target, curr, ans, index+1);
    }
}
