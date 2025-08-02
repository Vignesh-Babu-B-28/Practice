public class Mystery {
    private static int isNumber(int n) {
        int val = 0;
        while (n > 0) {
            val = val * 10 + n % 10;
            n /= 10;
        }
        return val;
    }
    public static boolean isMystery(int num) {
        for (int i = 1; i <= num / 2; i++) {
            int j = isNumber(i);
            if (i + j == num) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        boolean status;
        status = isMystery(580);
        System.out.println(status);
    }
}