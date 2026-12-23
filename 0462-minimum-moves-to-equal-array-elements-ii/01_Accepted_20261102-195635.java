import java.util.Arrays;

class Solution {
    public int minMoves2(int[] nums) {
        // 1. ਐਰੇ ਨੂੰ ਸੋਰਟ (Sort) ਕਰੋ
        Arrays.sort(nums);
        
        // 2. ਮੀਡੀਅਨ (ਵਿਚਕਾਰਲਾ ਨੰਬਰ) ਲੱਭੋ
        int median = nums[nums.length / 2];
        
        int totalMoves = 0;
        
        // 3. ਸਾਰੇ ਨੰਬਰਾਂ ਦਾ ਮੀਡੀਅਨ ਤੋਂ ਅੰਤਰ (Difference) ਜੋੜੋ
        for (int num : nums) {
            totalMoves += Math.abs(num - median);
        }
        
        return totalMoves;
    }
}