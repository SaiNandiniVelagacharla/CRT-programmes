class FibonacciRecursion {

    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int number = 6;
        System.out.println(fibonacci(number));
    }
}
/*OUTPUT:
D:\23701a05i0>javac binaryrecursion.java

D:\23701a05i0>java FibonacciRecursion
8
*/