class Solution {
    public int pivotIndex(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        int LS=0;

        for(int i=0;i<nums.length;i++){
            if(LS==sum-nums[i]){
                return i;
            } else{
                LS=LS+nums[i];
                sum=sum-nums[i];
            }
        }
        return -1;
    }
}