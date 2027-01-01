class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        HashMap<Character,Integer> mpp=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(mpp.containsKey(s.charAt(i))){
                mpp.put(s.charAt(i),mpp.get(s.charAt(i))+1);
            }
            else{
                mpp.put(s.charAt(i),1);
            }
            if(mpp.containsKey(t.charAt(i))){
                mpp.put(t.charAt(i),mpp.get(t.charAt(i))-1);
            }
            else{
                mpp.put(t.charAt(i),-1);
            }
        }
        for(char ch:mpp.keySet()){
            if(mpp.get(ch)!=0) return false;
        }
        return true;
    }
}