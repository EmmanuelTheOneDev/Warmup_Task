public class RemoveDuplicates {
    public int removeDuplicates(int[] numbers) {
        if (numbers.length == 0)  return 0;

        int store = 1;
        for (int index = 1; index < numbers.length; index++) {
            if (numbers[index] != numbers[store - 1]) {
                numbers[store] = numbers[index];
                store++;
            }
        }
        return store;
    }

}
