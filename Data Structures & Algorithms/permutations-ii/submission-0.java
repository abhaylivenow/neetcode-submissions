class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(nums, 0, ans);
        return ans;
    }

    public void solve(int[] nums, int index, List<List<Integer>> ans) {
        if(index == nums.length) {
            List<Integer> list = new ArrayList<>();
            for(int num : nums) {
                list.add(num);
            }
            if(!ans.contains(list)) {
                ans.add(new ArrayList<>(list));
            }
            return;
        }

        for(int i = index ; i < nums.length ; i++) {
            swap(i, index, nums);
            solve(nums, index+1, ans);
            swap(i, index, nums);
        }
    }

    public void swap(int i, int j, int[] nums) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}