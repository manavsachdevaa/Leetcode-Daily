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
        else if(rank[y_parent]>rank[x_parent]){
            parent[x_parent]=y_parent;
        }
        else{
            parent[x_parent]=y_parent;
            rank[y_parent]++;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        parent=new int[s.length()];
        rank=new int[s.length()];
        char[] temp2=s.toCharArray();

        Arrays.fill(rank,0);
        for(int i=0;i<s.length();i++){
            parent[i]=i;
        }
        for(List<Integer> pair:pairs){
            union(pair.get(0),pair.get(1));
        }
        HashMap<Integer,List<Integer>>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            int parent=find(i);
            if(!map.containsKey(parent)){
                map.put(parent,new ArrayList<>());
            }
            map.get(parent).add(i);
        }
        for(int key:map.keySet()){
            List<Integer> indices=map.get(key);
            StringBuilder sb=new StringBuilder();
            for(int idx:indices){
                sb.append(temp2[idx]);
            }
            char[] temp=sb.toString().toCharArray();
            Arrays.sort(temp);
            for(int j=0;j<indices.size();j++){
                 temp2[indices.get(j)]=temp[j];   
            }

        }
        return new String(temp2);
    }
}

