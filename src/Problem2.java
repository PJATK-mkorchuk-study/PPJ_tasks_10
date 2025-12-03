public class Problem2 {
    static void main(String[] args) {
        int[] a = {1, 4, 5, 7, 9, 10};
        for (int i = a[0]; i <= a[a.length-1]; ++i)
            System.out.printf("what=%2d ind=%2d%n",
                    i, binSearchRec(a, i, 0, a.length));
        System.out.println("**************");
        int[] b = {-1,1,3,4,6};
        for (int i = b[0]; i <= b[b.length-1]; ++i)
            System.out.printf("what=%2d ind=%2d%n",
                    i, binSearchRec(b, i, 0, b.length));
    }

    public static int binSearchRec(int[] a, int what, int from, int to) {
        if(from >= to) {
            return -1;
        }

        int result = binSearchRec(a, what, from + 1, to);

        if(a[from] == what) {
            result = from;

        }

        return result;
    }
}
