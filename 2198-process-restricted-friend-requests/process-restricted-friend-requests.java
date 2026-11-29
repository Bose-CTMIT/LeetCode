class Solution {
    static class UnionFind{
        private int[] parent;
        private int[] rank;
        public UnionFind(int n){
            parent=new int[n];
            rank=new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
            }
        }
        public int find(int x){
            if(parent[x]!=x){
                parent[x]=find(parent[x]);
            }
            return parent[x];
        }
        public void union(int x,int y){
            int rx=find(x);
            int ry=find(y);
            if(rx==ry){
                return;
            }
            if(rank[rx]<rank[ry]){
                parent[rx]=ry;
            }
            else if(rank[rx]>rank[ry]){
                parent[ry]=rx;
            }
            else{
                parent[ry]=rx;
                rx++;
            }
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf=new UnionFind(n);
        boolean[] res=new boolean[requests.length];

        for(int i=0;i<requests.length;i++){
            int ru=uf.find(requests[i][0]);
            int rv=uf.find(requests[i][1]);
            boolean valid=true;
            if(ru==rv){
                res[i]=true;
                continue;
            }
            for(int[] rest:restrictions){
                int rx=uf.find(rest[0]);
                int ry=uf.find(rest[1]);
                if((rx==ru && rv==ry) || (ru==ry && rv==rx)){
                    valid=false;
                    break;
                }
            }
            if(valid){
                uf.union(ru,rv);
            }
            res[i]=valid;
        }
        return res;
    }
}