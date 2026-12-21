class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> ans = new ArrayList<>();
        List<List<String>> test = new ArrayList<>();
        solve(ans, s, 0, wordDict, new ArrayList<>());

        return ans;
    }

    public void solve(List<String> ans, String s, int index, List<String> wordDict, List<String> list) {
        
        if(index == s.length()) {
            StringBuilder sb = new StringBuilder();
            for(int i = 0 ; i < list.size() ; i++) {
                sb.append(list.get(i));
                if(i != list.size()-1) {
                    sb.append(" ");
                }
            }
            ans.add(sb.toString());
            return;
        }

        for(int i = index+1 ; i <= s.length() ; i++) {
            if(wordDict.contains(s.substring(index, i))) {
                list.add(s.substring(index,i));
                solve(ans, s, i, wordDict, list);
                list.remove(list.size()-1);
            }
        }
        
    }
}