public class TrailingZeroFactiorialSolution {
    public static void main(String[] args) {
        int res = trailingZeros(1000);
        System.out.println(res);
    }

    public static int trailingZeros(int n) {
        int base = 5;
        int res = 0;

        while (true){

            res += Math.floorDiv(n,base);

            if (base > n){
                break;
            }
            base = base * 5;
        }

        return res;
    }
}
