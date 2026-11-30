class Solution {
    int[] parent;
    int[] rank;
    public int find(int x){
        if(x==parent[x]){
            return x;
        }
        return parent[x]=find(parent[x]);
    }
    public void union(int x,int y){
        int x_parent=find(x);
        int y_parent=find(y);
        if(x_parent==y_parent){
            return;
        }
        if(rank[x_parent]>rank[y_parent]){
            parent[y_parent]=x_parent;
        }
        else if(rank[x_parent]<rank[y_parent]){
            parent[x_parent]=y_parent;
        }
        else{
            parent[y_parent]=x_parent;
            rank[x_parent]++;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] ans=new boolean[requests.length];
        int k=0;
        parent=new int[n];
        rank=new int[n];
        Arrays.fill(rank,0);
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(int[] req:requests){
            int u=req[0];
            int v=req[1];
            boolean canfrnds=true;
            int u_parent=find(u);
            int v_parent=find(v);
            if(u_parent!=v_parent){
                for(int [] rest:restrictions){
                    int x=rest[0];
                    int y=rest[1];
                    int x_parent=find(x);
                    int y_parent=find(y);
                    if((x_parent==u_parent && y_parent==v_parent) ||(x_parent==v_parent && y_parent==u_parent)){
                        canfrnds=false;
                        break;
                    }
                }
            }
            if(canfrnds){
                union(u,v);
            }
            ans[k]=canfrnds;
            k++;


        }
        return ans;
    }
}