
class Subarray7 {
    public static void main(String[] args) {
        int arr[] = {1, 4, 2, 5, 1};
        int target = 7;
        int n = arr.length;
        int minLength = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = i; j < n; j++) {
                sum = sum + arr[j];

                if (sum > target) {
                    int length = j - i + 1;

                    if (length < minLength) {
                        minLength = length;
                    }
                }
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            System.out.println("No subarray found");
        } else {
            System.out.println("Smallest length: " + minLength);
        }
    }
}
