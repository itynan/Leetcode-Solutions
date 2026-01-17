package leetcode75;

class Solution {
    public String mergeAlternately(String word1, String word2) {
        String mergedWord ="";
        int min_len = Math.min(word1.length(),word2.length());
        int i = 0;
        for(i=0;i<min_len; i++){
            mergedWord += word1.charAt(i);
            mergedWord += word2.charAt(i);
        }
        if(word1.length() > min_len){
            mergedWord += word1.substring(min_len);
        }

        if(word2.length() > min_len){
            mergedWord += word2.substring(min_len);
        }
        return mergedWord;
    }


    public static void main(String[] args) {
        System.out.println(new Solution().mergeAlternately("ab", "pqrs"));
    }
}
