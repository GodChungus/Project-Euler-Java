public class Problem2 {
    public static void main(String[] args) {
        double phi = (1+Math.sqrt(5))/2;
        double phiConjugate = (1-Math.sqrt(5))/2;
        int answer = 0;
        int ithFibonacci;

        for(int i=1; i<=33; ++i) {
            ithFibonacci = (int) ((Math.pow(phi, i) - Math.pow(phiConjugate, i))/Math.sqrt(5));
            if(ithFibonacci%2==0) {
                answer += ithFibonacci;
            }
        }
        System.out.println(answer);
    }
}
