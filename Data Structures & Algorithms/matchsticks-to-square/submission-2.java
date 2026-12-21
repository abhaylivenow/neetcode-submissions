class Solution {
    public boolean makesquare(int[] matchsticks) {
        List<List<Integer>> ans = new ArrayList<>();
        int[] matches = new int[4];
        int sum = 0;
        for(int num : matchsticks) {
            sum += num;
        }
        int target = sum/4;
        return solve(matchsticks, 0, ans, new ArrayList<>(), target, matches);
        // for(List<Integer> list : ans) {
        //     System.out.println(list);
        // }
        // return ans.size() == 4;
    }

    public boolean solve(int[] matchsticks, int index, List<List<Integer>> ans, List<Integer> list, int target, int[] matches) {

        if(index == matchsticks.length) {
            return allValid(matches, target);
        }

        for(int i = 0 ; i < 4 ; i++) {
            
            if(matches[i] + matchsticks[index] <= target) {
                list.add(matchsticks[index]);
                matches[i] += matchsticks[index];
                if(solve(matchsticks, index + 1, ans, list, target, matches)) {
                    return true;
                }
                list.remove(list.size()-1);
                matches[i] -= matchsticks[index];
            }
        }
        return false;
    }

    public boolean allValid(int[] nums, int num) {
        boolean ans = false;
        for(int n : nums) {
            if(n != num) {
                return false;
            }
        }
        return true;
    }
}