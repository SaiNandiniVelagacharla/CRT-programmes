class SumOfSubsets {

    static void findSubsets(int[] arr, int index, int sum, int target, String subset) {
        if (sum == target) {
            System.out.println("{ " + subset + "}");
            return;
        }

        if (index == arr.length || sum > target) {
            return;
        }

        findSubsets(arr, index + 1, sum + arr[index], target, subset + arr[index] + " ");

        findSubsets(arr, index + 1, sum, target, subset);
    }

    public static void main(String[] args) {
        int[] arr = {10, 7, 5, 18, 12, 20, 15};
        int target = 35;

        findSubsets(arr, 0, 0, target, "");
    }
}
/*OUTPUT:
D:\23701a05i0>javac subsetR.java

D:\23701a05i0>java SumOfSubsets
{ 10 7 18 }
{ 10 5 20 }
{ 5 18 12 }
{ 20 15 }
*/