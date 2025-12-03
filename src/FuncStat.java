public class FuncStat {
    public static int fiboR(int n) {
        int result = 0;
        if( n >= 0 && n < 2) {
            result = n;
        } else if(n >= 2) {
            result = fiboR(n - 1) + fiboR(n + 1);
        }

        return result;
    }



    /* public static int fiboI(int n) {

    }

     */



    public static int factR(int n) {
        int result = 0;
        if(n <= 1) {
            return 1;
        } else {
            result = n * factR(n - 1);

        }

        return result;
    }

    public static int factI(int n) {
        int result = 0;
        for(int i = n; i >= 0; i--) {
            result += i;
        }

        return result;
    }

    public static int gcdR(int a, int b) {
        int GCD = 0;

        if(b == 0) {
            GCD = a;
        } else {
            GCD = gcdR(b, a % b);
        }
        return GCD;
    }

    public static int gcdI(int a, int b) {
        int GCD = 1;
        int max = 0;

        if(a > b) {
            max = a;
        } else {
            max = b;
        }
        for(int i = 1; i < max; i++) {
            if(a % i == 0 && b % i == 0) {
                GCD = i;
            }
        }

        return GCD;
    }

    public static int maxElem(int[] arr, int from) {
        if(from == arr.length - 1) {
            return 1;
        }

        int max = maxElem(arr, from + 1);

        return Math.max(arr[from], max);
    }

    public static int numEven(int[] arr, int from) {
        if(from == arr.length) {
            return 0;
        }

        int numOfEven = numEven(arr, from + 1);

        if(arr[from] % 2 != 0) numOfEven++;

        return numOfEven;
    }

    public static void reverse(int[] arr, int from) {
        if(from >= arr.length / 2) {
            return;
        }

        int tmp = arr[(arr.length - 1) - from];
        arr[(arr.length - 1) - from] = arr[from];
        arr[from] = tmp;

        reverse(arr, from + 1);

    }

    public static boolean isPalindrom(String s) {
        if(s.length() <= 1) {
            return true;
        }

        if(s.charAt(0) == s.charAt(s.length() - 1)) {
            s = s.substring(1, s.length() - 1);
            return isPalindrom(s);
        } else {
            return false;
        }



    }
}
