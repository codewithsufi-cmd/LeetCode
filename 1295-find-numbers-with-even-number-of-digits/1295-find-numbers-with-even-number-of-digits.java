class Solution {
    public int findNumbers(int[] nums) {
        int i=0,count=0;
        while(i<nums.length){
            int n=nums[i];
            int dig=(int)(Math.log10(n)+1);
            
            if(dig%2==0){
                count++;
            }
            i++;
        }
        
        return count;
    }
}