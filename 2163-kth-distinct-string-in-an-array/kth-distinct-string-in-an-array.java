class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> map=new LinkedHashMap<>();
        for(String str:arr){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        ArrayList<String> list=new ArrayList<>();
        for(String key:map.keySet()){
            int val=map.get(key);
            if(val==1){
                list.add(key);
            }
        }
        if(list.size()<k){
            return "";
        }
        return list.get(k-1);
    }
}