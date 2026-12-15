
class Subarray2 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3};
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                count++;
            }
        }

        System.out.println("Total subarrays: " + count);
    }
}
