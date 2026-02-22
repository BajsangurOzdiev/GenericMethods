package utils;
/**
 * Test class for GenericUtils.
 */
public class GenericUtilsTest {
    public static void main(String[] args) {

        System.out.println("--- GENERIC UTILS TEST ---\n");

        // TEST 1: Reverse a String array
        String[] words = {"Apple", "Banana", "Cherry", "Date"};
        System.out.println("Original String array:");
        printArray(words);

        GenericUtils.reverse(words);
        System.out.println("Reversed String array:");
        printArray(words);

        // TEST 2: Reverse an Integer array
        Integer[] numbers = {1, 2, 3, 4, 5};
        System.out.println("\nOriginal Integer array:");
        printArray(numbers);

        GenericUtils.reverse(numbers);
        System.out.println("Reversed Integer array:");
        printArray(numbers);

        // TEST 3: Sum of Double array
        Double[] doubleArray = {1.5, 2.5, 3.5};
        System.out.println("\nDouble array: ");
        printArray(doubleArray);
        System.out.println("Sum: " + GenericUtils.sum(doubleArray));

        // TEST 4: Sum of Integer array
        Integer[] intArray = {10, 20, 30, 40};
        System.out.println("\nInteger array: ");
        printArray(intArray);
        System.out.println("Sum: " + GenericUtils.sum(intArray));
    }
    /**
     * Helper method to print an array.
     * @param array The array to print
     * @param <T> Type of the array elements
     */
    private static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
