public class Array {
    public static void main(String[] args) {
     
        int nums[] = {2, 8, 4, 10};

        for (int i = 0; i < 4; i++) {
            if (nums[i] > 5) {
                nums[i] = nums[i] * 2;

            }
            System.out.println(nums[i]);

        }
    }
}