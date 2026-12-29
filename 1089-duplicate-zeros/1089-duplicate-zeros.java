class Solution {
    public void duplicateZeros(int[] arr) {
        int lastindx=arr.length-1,zeroes=0,i=0;
        
        while(i<=lastindx-zeroes){
            if(arr[i]==0){
                if(i==lastindx-zeroes){
                    arr[lastindx]=0;
                    lastindx--;
                    break;
                }
                zeroes++;
            }
            i++;
        }

        int NI=lastindx-zeroes,k=lastindx;

        while(NI>=0){
            if(arr[NI]==0){
                arr[k--]=0;
                arr[k--]=0;
            }else{
                arr[k--]=arr[NI];
            }
            NI--;
        }
    }
}