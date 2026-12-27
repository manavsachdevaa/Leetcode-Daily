class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int diff=map.size()-k;
        int sum=0;
        if(diff>0){
            ArrayList<Integer> list=new ArrayList<>();
            for(char key:map.keySet()){
                int val=map.get(key);
                list.add(val);
            }
            Collections.sort(list);
            for(int j=0;j<diff;j++){
                sum=sum+list.get(j);
            }
        }
        return sum;
    }
}
