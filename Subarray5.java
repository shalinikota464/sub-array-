
class Subarray5 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3};
        int n = arr.length;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int sum = 0;

                for (int k = i; k <= j; k++) {
                    sum = sum + arr[k];
                }

                if (sum > max) {
                    max = sum;
                }
            }
        }

        System.out.println("Maximum sum: " + max);
    }
}
