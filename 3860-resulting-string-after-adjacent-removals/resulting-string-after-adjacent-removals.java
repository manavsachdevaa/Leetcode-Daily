class Solution {
    public String resultingString(String s) {
        Stack<Character> stk=new Stack<>();
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(stk.isEmpty()){
                stk.push(arr[i]);
            }
            else{
                char top=stk.peek();
                int diff=Math.abs(arr[i]-top);
                if(diff==1 || diff==25){
                    stk.pop();
                }
                else{
                    stk.push(arr[i]);
                }
            }
        }
        if(stk.isEmpty()){
            return "";
        }
        StringBuilder sb=new StringBuilder();
        while(!stk.isEmpty()){
            sb.append(stk.pop());
        }
        return sb.reverse().toString();

    }
}