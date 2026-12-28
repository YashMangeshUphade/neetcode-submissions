class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder test = new StringBuilder();
        
        for(int i=0;i<strs[0].length();i++){
            Character c = strs[0].charAt(i);
            for(int j=0;j<strs.length;j++){
                if(i>= strs[j].length()||strs[j].charAt(i)!=c){
                    return test.toString();
                }
            }
            test.append(strs[0].charAt(i));
        }
        return test.toString();
    }
}