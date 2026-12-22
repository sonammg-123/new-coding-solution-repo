class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for(int i = 0 ; i < s.length() ; i++){
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;

        for(int count : freq){
            if(count > 0){
                distinct++;
            }
        }

        if(distinct <= k){
            return 0;
        }

        int remove = distinct - k;
        int deletions = 0;

        Arrays.sort(freq);

        for(int i = 0 ; i < 26 && remove > 0 ; i++){
            if(freq[i] > 0){
                deletions += freq[i];
                remove--;
            }
        }
        return deletions;
    }
}
