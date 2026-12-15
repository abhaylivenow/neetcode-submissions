class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve(n, ans, new ArrayList<>(), 0, 0);
        return ans;
    }

    public void solve(int n, List<String> ans, List<Character> list, int open, int close) {
        
        if(open == n && close == n) {
            StringBuilder sb = new StringBuilder();
            for(char c : list) {
                sb.append(c);
            }
            ans.add(sb.toString());
            return;
        }

        if(open < n) {
            list.add('(');
            solve(n, ans, list, open+1, close);
            list.remove(list.size()-1);
        }
        if(close < open) {
            list.add(')');
            solve(n, ans, list, open, close+1);
            list.remove(list.size()-1);
        }
    }

}
