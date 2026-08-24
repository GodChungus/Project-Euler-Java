public class Problem7 {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        for (int i = 2; i * i <= n; ++i) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int count = 1;
        int answer;
        for(int i=3; i<=1000000; i+=2) {
            if (isPrime(i)) {
                count++;
                if (count == 10001) {
                    System.out.println(i);
                    break;
                }
            }
        }
    }
}
