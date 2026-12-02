public class Palindrome {
    public boolean isPalindrome(String words) {
        if(words == null) return false;

        String joinedWords = words.replaceAll("[^a-zA-Z]", "").toLowerCase();

        if(joinedWords.isEmpty() || joinedWords.length() == 1) return true;

        for(int forwardIndex = 0, backwardIndex = joinedWords.length() -1;
            forwardIndex < backwardIndex; forwardIndex++,backwardIndex --){
            if(joinedWords.charAt(forwardIndex) != joinedWords.charAt(backwardIndex)){
                return  false;
            }
        }

        return true;
    }
}
