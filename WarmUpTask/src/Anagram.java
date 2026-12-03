public class Anagram {
    public boolean isAnagram(String firstString, String secondString) {
        if(firstString.length() != secondString.length()) return false;
        int count = 0;

        for(int index = 0; index < firstString.length(); index++) {
            for(int secondIndex = 0; secondIndex < secondString.length(); secondIndex++) {
                if(firstString.charAt(index) == secondString.charAt(secondIndex)){
                    count++;
                }
            }
        }

        return count == secondString.length();

    }
}
