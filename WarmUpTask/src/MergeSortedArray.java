public class MergeSortedArray {
    public int[] merge(int[] firstArray, int[] secondArray) {
        int[] newArray = new int[firstArray.length + secondArray.length];
        int firstIndex = 0;
        int secondIndex = 0;
        int mergedIndex = 0;

        while (firstIndex < firstArray.length && secondIndex < secondArray.length) {
            if (firstArray[firstIndex] <= secondArray[secondIndex]) {
                newArray[mergedIndex++] = firstArray[firstIndex++];
            } else {
                newArray[mergedIndex++] = secondArray[secondIndex++];
            }
        }

        while (firstIndex < firstArray.length) {
            newArray[mergedIndex++] = firstArray[firstIndex++];
        }
        while (secondIndex < secondArray.length) {
            newArray[mergedIndex++] = secondArray[secondIndex++];
        }

        return newArray;
    }
}
