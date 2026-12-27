class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int b:bulbs){
            map.put(b,map.getOrDefault(b,0)+1);
        }
        ArrayList<Integer> list=new ArrayList<>();
        for(int key:map.keySet()){
            int val=map.get(key);
            if(val%2!=0){
                list.add(key);
            }
        }
        Collections.sort(list);
        return list;
    }
}
