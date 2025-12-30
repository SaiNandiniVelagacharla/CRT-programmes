class FactorialRecursion {

    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int number = 5;
        System.out.println(factorial(number));
    }
}
/*OUTPUT:
D:\23701a05i0>javac linearrecursion.java

D:\23701a05i0>java FactorialRecursion
120
*/