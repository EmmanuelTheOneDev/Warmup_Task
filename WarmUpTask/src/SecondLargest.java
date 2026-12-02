public class SecondLargest {
    public int getSecondLargest(int[] arrayOfNumbers) {
        if(isAllDuplicates(arrayOfNumbers)) return -1;

        int [] sortedArray = sort(arrayOfNumbers);
        int largest = arrayOfNumbers[sortedArray.length-1];
        int secondLargest = arrayOfNumbers[0];

        for (int number : sortedArray) {
            if (number < largest && number > secondLargest) {
                secondLargest = number;
            }
        }

        return secondLargest;
    }

    private int [] sort(int[] arrayOfNumbers) {
        int temp;
        for(int index = 0; index < arrayOfNumbers.length; index++) {
            for(int counter = 0; counter < arrayOfNumbers.length; counter++) {
                if(arrayOfNumbers[counter] > arrayOfNumbers[index]) {
                    temp = arrayOfNumbers[counter];
                    arrayOfNumbers[counter] = arrayOfNumbers[index];
                    arrayOfNumbers[index] = temp;
                }
            }
        }
        return  arrayOfNumbers;
    }

    private boolean isAllDuplicates(int[] arrayOfNumbers) {
        int checker = 1;

        for(int index = 1; index < arrayOfNumbers.length; index++){
            if (arrayOfNumbers[index] == arrayOfNumbers[0]) checker++;
        }
        return checker == arrayOfNumbers.length;
    }
}
