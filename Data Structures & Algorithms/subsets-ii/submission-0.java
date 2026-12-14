class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, new ArrayList<>(), ans, 0);
        return ans;
    }

    public void solve(int[] nums, List<Integer> list, List<List<Integer>> ans, int index) {
        if(index == nums.length) {
            ans.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[index]);
        solve(nums, list, ans, index + 1);
        int nextIndex = index+1;
        while(nextIndex < nums.length && nums[nextIndex] == nums[index]) {
            nextIndex++;
        }
        list.remove(list.size()-1);
        solve(nums, list, ans, nextIndex);
    }
}
