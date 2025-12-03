public class Problem5 {
    static void main(String[] args) {
        printEgyptian( 4, 8);
        printEgyptian( 8, 4);
        printEgyptian( 3, 4);
        printEgyptian( 7, 9);
        printEgyptian( 0, 8);
        printEgyptian( 7, 0);
        printEgyptian( 21, 31);
        printEgyptian(123, 43);
    }

    static void printEgyptian(int n, int d) {
        IO.print(n + "/" + d + " -> ");
        egyptian(n, d);
        IO.println();
    }

    static void egyptian(int n, int d) {
        if(d == 0) {
            System.out.print("Denominator is 0!!!");
            return;
        }

        if(n == 0) {
            System.out.print("0");
            return;
        }

        if (d % n == 0) {
            System.out.print("1/" + (d / n));
            return;
        }

        if (n > d) {
            System.out.print((n / d) + " + ");
            egyptian(n % d, d);
            return;
        }

        int x = (d / n) + 1;

        System.out.print("1/" + x + " + ");

        egyptian(n * x - d, d * x);


    }
}
