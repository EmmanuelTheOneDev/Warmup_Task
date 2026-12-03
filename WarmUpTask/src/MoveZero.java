import java.util.Arrays;

public class MoveZero {
    public int [] moveZeros(int[] numbers) {
        int endIndex = numbers.length-1;
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] == 0) {
                int store = numbers[endIndex];
                numbers[endIndex] = numbers[index];
                numbers[index] = store;
                endIndex--;
            }
        }

        return numbers;
    }
}
