class LexicographicalOrder {

    static void printLexico(int current, int n) {
        if (current > n) {
            return;
        }

        System.out.println(current);

        for (int i = 0; i <= 9; i++) {
            printLexico(current * 10 + i, n);
        }
    }

    public static void main(String[] args) {
        int n = 25;

        for (int i = 1; i <= 9; i++) {
            printLexico(i, n);
        }
    }
}
/*OUTPUT:
D:\23701a05i0>javac lexicographical.java

D:\23701a05i0>java LexicographicalOrder
1
10
11
12
13
14
15
16
17
18
19
2
20
21
22
23
24
25
3
4
5
6
7
8
9
*/