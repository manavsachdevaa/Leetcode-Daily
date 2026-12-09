class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] mat=new boolean[128][128];
        for(char [] arr:mappings){
            mat[arr[0]][arr[1]]=true;
        }
        for(int i=0;i<=s.length()-sub.length();i++){
            boolean found=true;
            int k=0;
            for(int j=i;j<i+sub.length();j++){
                if(sub.charAt(k)!=s.charAt(j) && !mat[sub.charAt(k)][s.charAt(j)]){
                        found=false;
                        break;
                }
                else{
                    k++;
                }
            }
            if(found){
                return found;
            }
        }
        return false;
    }
}