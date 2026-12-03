public class TwoSum {
    public int[] twoSum(int[] arrayOfNumbers, int target) {

        for(int index = 0; index < arrayOfNumbers.length; index++){
            for(int counter = 1; counter < arrayOfNumbers.length; counter++){
                int sum = arrayOfNumbers[index] + arrayOfNumbers[counter];
                if(sum == target) return  new int[]{index,counter};
            }
        }

        return new int[]{-1,-1};
    }
}
