class Solution {
    public List<List<Integer>> generate(int numRows) {
        //question is given row and column tell element 
        //formula is r-1Cc-1
        //in main code nCr(r-1,c-1)
        // static void nCr(int r,int c){
        //     long res = 1;
        //         //r =5 and c = 3
        //     for(int i=0;i<c;i++){
        //         res = res *(r-i);  res = 4*3
        //         res = res/(i+1);   res = 1*2  -- res = 6            
        //     }
        // }
        // return res;
       
       //question is to print n row of triangle
    //    int ans = 1;
    //    print(ans);
    //    for(int i<1;i<n;i++){   suppose n = 6 so loop runs till 5
        
    //     ans = ans*(row-i);    forumla is R-1cC-1
    //     ans = ans/i;
    //     print(ans;)
       
       //print whole pascal traingle by optimized approach
       List<List<Integer>> ans = new ArrayList<>();
       for(int i=1;i<=numRows;i++){
        ans.add(generateRow(i));
        
       }
       return ans;
    }

       public List<Integer> generateRow(int row){
        long ans = 1;
        List<Integer> ansRow = new ArrayList<>();
        ansRow.add(1);          //every row start with 1
        for(int col=1;col <row;col++){        //column start with 1 bccz 1 already there and row tak jayega bcz if row  = 6 there are 6 element and 1 is already there so only 5 element are needed to find 
            ans = ans * (row-col);
            ans = ans/col;

            ansRow.add((int)ans);
        }
        return ansRow;
       }
}
 
       
    
