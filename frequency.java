public class frequency {
    public static void main(String[] args) {

        int n = 11212345;
        for (int i = 0; i <= 9; i++) {
            int temp = n; 
            int count = 0;
            while (temp != 0) {

                int digit = temp % 10;

                if (digit == i) {
                    count++;
                }

                temp /= 10;
            }

            if (count > 0) {
                System.out.println(i + " -> " + count);
            }
        }
    }
}