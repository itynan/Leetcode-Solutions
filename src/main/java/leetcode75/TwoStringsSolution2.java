package leetcode75;

class TwoStringsSolution2 {
    public String mergeAlternately(String wordOne, String wordTwo) {

        String mergedWord = "";
        int maxLength = Math.max(wordOne.length() , wordTwo.length()) ;
        for (int i = 0; i < maxLength; i++) {
            //inefficient implementation due to String immutability.
            if (i < wordOne.length()) {
                mergedWord += wordOne.charAt(i);
            }//+= forces creation of new String obj every iter, resulting in O(N^2)
            if (i < wordTwo.length()) {
                mergedWord += wordTwo.charAt(i);
            }
        }

        return mergedWord;
    }

    public static void main(String[] args) {
        //apbqrs
        System.out.println(new TwoStringsSolution2().mergeAlternately("ab", "pqrs"));
    }

}