class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int score=0;
        for(int i=0;i<word.length();i++){
            for(int j=0;j<chars.length();j++){
                if(word.charAt(i)==chars.charAt(j)){
                    if(limits[j]>0){
                        score++;
                        limits[j]-=1;
                    }
                    break;
                }
            }
        }
        return score;
    }
}