import java.util.Arrays;

public class freqwitharray {
    public static void main(String[] args) {
        int number = 1212442356;
        int[] arr = new int[10];
        for (int i = 0; i <= 9; i++) {
            int temp = number;
            while (temp != 0) {
                int digit = temp % 10;
                temp /= 10;
                // arr[digit]++;
                if (digit == i) {
                    arr[digit]++;
                }

            }
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                System.out.println(i + "-> " + arr[i]);
            }
        }

    }
}
