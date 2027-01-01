class Solution {
    public boolean checkIfExist(int[] arr) {
        int i=0;
        Set<Integer> set = new HashSet<>();
        while(i<arr.length){
            if(set.contains(arr[i]*2) || (set.contains(arr[i]/2) && arr[i]%2==0)){
                return true;
            } else{
                set.add(arr[i]);
                i++;
            }
        }
        return false;
    }
}