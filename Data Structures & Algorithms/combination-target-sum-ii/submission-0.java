class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        solve(candidates, target, new ArrayList<>(), ans, 0);
        return ans;
    }

    public void solve(int[] nums, int target, List<Integer> list, List<List<Integer>> ans, int index) {
        if(target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        if(index == nums.length || target < 0) {
            return;
        }

        list.add(nums[index]);
        solve(nums, target - nums[index], list, ans, index+1);
        int nextIndex = index + 1;
        while(nextIndex < nums.length && nums[nextIndex] == nums[index]) {
            nextIndex++;
        }
        list.remove(list.size()-1);
        solve(nums, target, list, ans, nextIndex);
    }
}
