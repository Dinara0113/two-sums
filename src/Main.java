
public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 6, 7, 8};
        int target = 11;

        findTwoSum(arr, target);
    }

    /**
     * Метод ищет два числа в отсортированном массиве,
     * сумма которых равна target.
     */
    public static void findTwoSum(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println(arr[left] + " + " + arr[right] + " = " + target);
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Нет пары чисел с суммой " + target);
    }
}
