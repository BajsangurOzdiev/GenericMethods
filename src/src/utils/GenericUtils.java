package utils;
/**
 * A utility class for generic operations on arrays.
 */
public class GenericUtils {
    /**
     * Reverses the elements of a generic array in-place.
     * @param <T> The type of the array elements
     * @param array The array to reverse
     */
    public static <T> void reverse(T[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            // Swap elements
            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }
    /**
     * Calculates the sum of an array of Numbers.
     * @param <T> Type extending Number
     * @param array Array of Number elements
     * @return Sum of all elements as double
     */
    public static <T extends Number> double sum(T[] array) {
        double total = 0.0;
        for (T element : array) {
            total += element.doubleValue();
        }
        return total;
    }
}
