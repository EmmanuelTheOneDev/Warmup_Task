public class LongestCommonPrefix {
    public String commonPrefix(String[] words) {
        if(words.length == 1) return words[0];
        String commonPrefix = "";
        String word = words[0];

        for(int index = 1; index < words.length; index++){
            String nextWord = words[index];
            for(int counter = 0; counter < nextWord.length(); counter++){
                if(nextWord.charAt(counter) != word.charAt(counter)) {
                    return  commonPrefix;
                }
                if (nextWord.charAt(counter) == word.charAt(counter)){
                    commonPrefix += nextWord.charAt(counter);
                }
            }
            word = commonPrefix;
            commonPrefix = "";
        }
        return  commonPrefix;
    }
}
