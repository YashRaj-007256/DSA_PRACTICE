
class Solution {
    public int maximumSum(int[] arr) {

        int noDelete = arr[0];
        int oneDelete = 0;
        int result = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int curr = arr[i];

            oneDelete = Math.max(
                noDelete,
                oneDelete + curr
            );

            noDelete = Math.max(
                curr,
                noDelete + curr
            );

            result = Math.max(result, oneDelete);
            result = Math.max(result, noDelete);
        }

        return result;
    }
}
