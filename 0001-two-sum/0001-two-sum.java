class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            int lf=target-nums[i];
            if(map.containsKey(lf)){
                return new int[]{
                    i,map.get(lf)
                };
            }
                else{
                    map.put(nums[i],i);
                }
            }
            return new int[]{
                -1,-1
            };
        }
    }
