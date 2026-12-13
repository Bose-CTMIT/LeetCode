class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res=new ArrayList<>();
        for(int i=1;i<=numRows;i++){
            res.add(fun(i));
        }
        return res;
        /*for(int i=0;i<numRows;i++){
            List<Integer> r=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if(j==0 || j==i){
                    r.add(1);
                }
                else{
                    List<Integer> pre=res.get(i-1);
                    r.add(pre.get(j-1)+pre.get(j));
                }
            }
            res.add(r);
        }
        return res;
        */
    }
    public static List<Integer> fun(int row){
        int ans=1;
        List<Integer> r=new ArrayList<>();
        r.add(1);
        for(int c=1;c<row;c++){
            ans=ans*(row-c);
            ans=ans/c;
            r.add((int)ans);
        }
        return r;
    }
}