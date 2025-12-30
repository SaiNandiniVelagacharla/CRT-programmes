class SumOfSubsetsBacktracking {

    static void sumOfSubsets(int[] arr, int target, int index, int[] subset, int subsetSize, int currentSum) {
        if (currentSum == target) {
            System.out.print("{ ");
            for (int i = 0; i < subsetSize; i++) {
                System.out.print(subset[i] + " ");
            }
            System.out.println("}");
            return;
        }

        for (int i = index; i < arr.length; i++) {
            if (currentSum + arr[i] <= target) {
                subset[subsetSize] = arr[i];
                sumOfSubsets(arr, target, i + 1, subset, subsetSize + 1, currentSum + arr[i]);
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 7, 5, 18, 12, 20, 15};
        int target = 35;
        int[] subset = new int[arr.length];

        sumOfSubsets(arr, target, 0, subset, 0, 0);
    }
}
/*OUTPUT:
D:\23701a05i0>javac subsetsB.java

D:\23701a05i0>java SumOfSubsetsBacktracking
{ 10 7 18 }
{ 10 5 20 }
{ 5 18 12 }
{ 20 15 }
*/