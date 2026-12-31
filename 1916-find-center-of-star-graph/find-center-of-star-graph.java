class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int[] arr:edges){
            int u=arr[0];
            int v=arr[1];
            map.put(u,map.getOrDefault(u,0)+1);
            map.put(v,map.getOrDefault(v,0)+1); 

        }
        for(int key:map.keySet()){
            int val=map.get(key);
            if(val==edges.length){
                return key;
            }
        }
        return -1;
    }
}