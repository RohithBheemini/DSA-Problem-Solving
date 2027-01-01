class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Character> mpp=new HashMap<>();
        HashMap<Character,Character> mpp2=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(mpp.containsKey(s.charAt(i))){
                if(mpp.get(s.charAt(i)).equals(t.charAt(i))){
                    continue;
                }
                else{
                    return false;
                }
            }
            else{
                mpp.put(s.charAt(i),t.charAt(i));
            }
            if(mpp2.containsKey(t.charAt(i))){
                if(mpp2.get(t.charAt(i)).equals(s.charAt(i))){
                    continue;
                }
                else{
                    return false;
                }
            }
            else{
                mpp2.put(t.charAt(i),s.charAt(i));
            }
        }
        return true;
    }
}