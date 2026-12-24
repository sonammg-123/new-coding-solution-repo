class Solution {
    public int bulbSwitch(int n) {
        
        // i can use basic multiplication
         //i dont even know  if this is an array

        int answer = 0;
        for(int i = 1 ; i * i <= n ; i++){
             answer++;
        }    

        return answer;
    }
}
