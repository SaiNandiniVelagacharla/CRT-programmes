class CombinationSumBacktracking {

    static void combinationSum(int[] arr, int target, int index, int[] combination, int combSize, int currentSum) {
        if (currentSum == target) {
            System.out.print("[ ");
            for (int i = 0; i < combSize; i++) {
                System.out.print(combination[i] + " ");
            }
            System.out.println("]");
            return;
        }

        if (currentSum > target || index == arr.length) {
            return;
        }

        combination[combSize] = arr[index];
        combinationSum(arr, target, index, combination, combSize + 1, currentSum + arr[index]);

        combinationSum(arr, target, index + 1, combination, combSize, currentSum);
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5};
        int target = 8;
        int[] combination = new int[target];

        combinationSum(arr, target, 0, combination, 0, 0);
    }
}
/*OUTPUT:
D:\23701a05i0>javac combination1.java

D:\23701a05i0>java CombinationSumBacktracking
[ 2 2 2 2 ]
[ 2 3 3 ]
[ 3 5 ]
*/