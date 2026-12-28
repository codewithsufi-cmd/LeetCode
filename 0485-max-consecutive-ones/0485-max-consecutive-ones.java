class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i=0;
        int max_count=0,count=0;

        while(i<nums.length){
            if(nums[i]==0){
                max_count=Math.max(max_count,count);
                count=0;
                i++;
                continue;
            }
            count++;
            i++;
        }

        return Math.max(max_count,count);
    }
}