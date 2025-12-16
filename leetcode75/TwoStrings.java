class Solution {
    public String mergeAlternately(String word1, String word2) {
        String word3 ="";
        int min_len = Math.min(word1.length(),word2.length());
        int i = 0;
        for(i=0;i<min_len; i++){
            word3 += word1.charAt(i);
            word3 += word2.charAt(i);
        }
        if(word1.length() > min_len){
            word3 += word1.substring(min_len);
        }

        if(word2.length() > min_len){
            word3 += word2.substring(min_len);
        }
        return word3;
    }


    public static void main(String[] args) {
        System.out.println(new Solution().mergeAlternately("ab", "pqrs"));
    }
}
