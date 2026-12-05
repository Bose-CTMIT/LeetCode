class Solution {
    public int commonFactors(int a, int b) {
        int g=gcd(a,b);
        int count=0;
        for(int i=1; i*i<=g;i++){
            if(g%i==0){
                count+=(i*i==g)?1:2;
            }
        }
        return count;
    }
    public int gcd(int a,int b){
        /*while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;*/
        if(b==0) return a;
        return gcd(b,a%b);
    }
}