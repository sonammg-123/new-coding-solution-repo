class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        StringBuilder o = new StringBuilder();

        for(int i = 0 ; i < words.length ; i++){
            o.append(words[i]);

            if(o.toString().equals(s)){
                return true;
            }

            if(o.length() >= s.length()){
                return false;
            }
        }

        return false;
    }
}
