public class Anagram {
    public boolean isAnagram(String firstString, String secondString) {
        if(firstString.length() != secondString.length()) return false;
        int count = 0;

        for(int index = 0; index < firstString.length(); index++) {
            String letter =  firstString.charAt(index) + "";
            if(secondString.contains(letter)) {
                count++;
            }
        }

        return count == secondString.length();

    }
}
