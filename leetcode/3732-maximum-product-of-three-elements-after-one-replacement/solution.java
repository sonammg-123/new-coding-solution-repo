class Solution {
    public long maxProduct(int[] nums) {
        

        long largest = 0;
        long secondlargest = 0;

        for(int num : nums){
             long value = Math.abs((long) num);

             if(value > largest){
                secondlargest = largest;
                largest = value;
             } else if ( value > secondlargest){
                 secondlargest = value;
             }
        }

        return largest * secondlargest * 100000;
    }
}
