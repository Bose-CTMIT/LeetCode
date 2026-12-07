class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr=hamsters.toCharArray();
        int n=arr.length;
        int res=0;
        for(int i=0;i<n;i++){
            if(arr[i] =='H'){
                if(i>0 && arr[i-1]=='.'){}
                if(i+1<n && arr[i+1]=='.'){
                    res++;
                    i+=2;
                } else if(i>0 && arr[i-1]=='.'){
                    res++;
                } else return -1;
            }
        }
        return res;
    }
}