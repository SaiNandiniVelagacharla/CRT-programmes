class TailRecursion {

    static void printNumbers(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printNumbers(n - 1);
    }

    public static void main(String[] args) {
        printNumbers(5);
    }
}
/*OUTPUT:
D:\23701a05i0>javac tailrecursion.java

D:\23701a05i0>java TailRecursion
5
4
3
2
1
*/