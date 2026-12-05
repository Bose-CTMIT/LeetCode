class Solution {
    public int nextGreaterElement(int n) {
        char[] digit=String.valueOf(n).toCharArray();
        int i=digit.length-2;
        while(i>=0 && digit[i]>=digit[i+1]) i--;
        
        if(i<0) return -1;

        int j=digit.length-1;
        while(digit[j]<=digit[i]) j--;
        swap(digit,i,j);

        rev(digit,i+1,digit.length-1);
        long res= Long.parseLong(new String(digit));
        return res>Integer.MAX_VALUE?-1:(int) res;
    }
    public void swap(char[] digit,int i,int j){
        char temp=digit[i];
        digit[i]=digit[j];
        digit[j]=temp;
    }
    public void rev(char[] digit, int i, int j){
        while(i<j){
            swap(digit,i,j);
            i++;
            j--;
        }
    }
}