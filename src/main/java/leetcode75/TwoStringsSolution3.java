package leetcode75;

public class TwoStringsSolution3 {

    public String mergeAlternately(String wordOne, String wordTwo) {
        int len = Math.max(wordOne.length(), wordTwo.length());
        //presize
        StringBuilder sbWord = new StringBuilder(wordOne.length() + wordTwo.length());
        for (int i = 0; i < len; i++) {
            if (i < wordOne.length()) {
                sbWord.append(wordOne.charAt(i));
            }
            if (i < wordTwo.length()) {
                sbWord.append(wordTwo.charAt(i));
            }
        }
        return sbWord.toString();
    }
    public static void main(String[] args) {
        //apbqrs
        System.out.println(new TwoStringsSolution3().mergeAlternately("ab", "pqrs"));
    }

}
