class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] req = new int[26];
        for(String word : words2){
            int[] freq = new int[26];
            for(char c : word.toCharArray()){
                freq[c-'a']++;
            }
            for(int i=0;i<26;i++){
                req[i] = Math.max(req[i], freq[i]);
            }
        }
        List<String> ans = new ArrayList<>();
        for(String word : words1){
            int[] freq = new int[26];
            for(char c : word.toCharArray()){
                freq[c-'a']++;
            }
            boolean valid = true;
            for(int i=0;i<26;i++){
                if(freq[i]<req[i]){
                    valid = false;
                    break;
                }
            }
            if(valid){
                ans.add(word);
            }
        }
        return ans;
    }
}