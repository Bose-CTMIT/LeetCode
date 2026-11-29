class Solution {
    public void duplicateZeros(int[] arr) {
        int l=0,r=arr.length-1;
        while(l<r){
            if(arr[l]==0){
                r--;
            }
            l++;
        }
        int k=arr.length-1;
        if(l==r && arr[l]==0){
            arr[k--]=0;
            r--;
        }
        for(int i=r;i>=0;i--){
            if(arr[i]==0){
                arr[k--]=0;
            }
            arr[k--]=arr[i];
        }
    }
}