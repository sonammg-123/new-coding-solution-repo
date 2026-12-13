
import java.util.*;

class Solution {
    public long countPairs(int[] nums, int d) {

        int[] velunorika = nums;

        HashMap<Integer, Integer> map = new HashMap<>();

        long ans = 0;

        for (int j = 0; j < velunorika.length; j++) {

            int eligibleIndex = j - d;

            if (eligibleIndex >= 0) {
                int previousSum = digitSum(velunorika[eligibleIndex]);

                map.put(previousSum,
                    map.getOrDefault(previousSum, 0) + 1);
            }

            int sum = digitSum(velunorika[j]);

            ans += map.getOrDefault(sum, 0);
        }

        return ans;
    }

    public int digitSum(int num) {

        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        return sum;
    }
}
