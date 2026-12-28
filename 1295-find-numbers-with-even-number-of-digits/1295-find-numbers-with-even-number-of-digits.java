class Solution {
    public int findNumbers(int[] nums) {
        int i=0,count=0;
        while(i<nums.length){
            int n=nums[i];
            if((n>=10 && n<=99) || (n>=1000 && n<=9999) || (n>=100000 && n<=999999)){
                count++;
            }
            i++;
        }
        
        return count;
    }
}