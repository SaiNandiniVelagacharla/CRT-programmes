class HeadRecursion {

    static void printNumbers(int n) {
        if (n == 0) {
            return;
        }
        printNumbers(n - 1);
        System.out.println(n);
    }

    public static void main(String[] args) {
        printNumbers(5);
    }
}
/*OUTPUT:
D:\23701a05i0>javac headrecursion.java

D:\23701a05i0>java HeadRecursion
1
2
3
4
5
*/