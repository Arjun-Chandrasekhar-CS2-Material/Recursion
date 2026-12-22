package recursion;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class RecursionTest {

    @Test
    void testPrintAsterisks() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(outContent));

            Recursion.printAsterisks(5);
            assertEquals("*****", outContent.toString().strip());

            outContent.reset();
            Recursion.printAsterisks(1);
            assertEquals("*", outContent.toString().strip());

            outContent.reset();
            Recursion.printAsterisks(0);
            assertEquals("", outContent.toString().strip());
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    void testReverseArray() {
        Recursion recursion = new Recursion();

        int[] oddLength = {1, 2, 3, 4, 5};
        recursion.reverse(oddLength);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, oddLength);

        int[] evenLength = {1, 2, 3, 4};
        recursion.reverse(evenLength);
        assertArrayEquals(new int[]{4, 3, 2, 1}, evenLength);

        int[] singleElement = {1};
        recursion.reverse(singleElement);
        assertArrayEquals(new int[]{1}, singleElement);

        int[] empty = {};
        recursion.reverse(empty);
        assertArrayEquals(new int[]{}, empty);

        int[] duplicates = {7, 7, 7};
        recursion.reverse(duplicates);
        assertArrayEquals(new int[]{7, 7, 7}, duplicates);
    }

    @Test
    void testReverseString() {
        assertEquals("cba", Recursion.reverse("abc"));
        assertEquals("edcba", Recursion.reverse("abcde"));
        assertEquals("", Recursion.reverse(""));
        assertEquals("a", Recursion.reverse("a"));
        assertEquals("!olleh", Recursion.reverse("hello!"));
        assertEquals("  ab", Recursion.reverse("ba  "));
    }

    @Test
    void testIsPalindrome() {
        assertTrue(Recursion.isPalindrome("racecar"));
        assertTrue(Recursion.isPalindrome("level"));
        assertTrue(Recursion.isPalindrome("noon"));
        assertTrue(Recursion.isPalindrome("a"));
        assertTrue(Recursion.isPalindrome(""));

        assertFalse(Recursion.isPalindrome("hello"));
        assertFalse(Recursion.isPalindrome("ab"));
        assertFalse(Recursion.isPalindrome("Aa"));
        assertFalse(Recursion.isPalindrome("Madam"));
    }

    @Test
    void testPower() {
        assertEquals(1, Recursion.power(2, 0));
        assertEquals(2, Recursion.power(2, 1));
        assertEquals(4, Recursion.power(2, 2));
        assertEquals(27, Recursion.power(3, 3));
        assertEquals(1024, Recursion.power(2, 10));
        assertEquals(1, Recursion.power(0, 0));
        assertEquals(0, Recursion.power(0, 5));
        assertEquals(1, Recursion.power(-1, 0));
        assertEquals(-8, Recursion.power(-2, 3));
        assertEquals(16, Recursion.power(-2, 4));
    }

    @Test
    void testBinarySearchOddLengthArray() {
        int[] arr = {1, 3, 5, 7, 9};

        assertEquals(0, Recursion.binarySearch(arr, 1));
        assertEquals(2, Recursion.binarySearch(arr, 5));
        assertEquals(4, Recursion.binarySearch(arr, 9));
        assertEquals(-1, Recursion.binarySearch(arr, 6));
        assertEquals(-1, Recursion.binarySearch(arr, 0));
        assertEquals(-1, Recursion.binarySearch(arr, 10));
    }

    @Test
    void testBinarySearchEmptyAndSingleElementArrays() {
        assertEquals(-1, Recursion.binarySearch(new int[]{}, 1));
        assertEquals(-1, Recursion.binarySearch(new int[]{}, -1));

        assertEquals(0, Recursion.binarySearch(new int[]{42}, 42));
        assertEquals(-1, Recursion.binarySearch(new int[]{42}, 41));
        assertEquals(-1, Recursion.binarySearch(new int[]{42}, 43));
    }

    @Test
    void testBinarySearchEvenLengthArray() {
        int[] arr = {-10, -3, 0, 4, 8, 15};

        assertEquals(0, Recursion.binarySearch(arr, -10));
        assertEquals(2, Recursion.binarySearch(arr, 0));
        assertEquals(5, Recursion.binarySearch(arr, 15));
        assertEquals(-1, Recursion.binarySearch(arr, -4));
        assertEquals(-1, Recursion.binarySearch(arr, 16));
    }

    @Test
    void testBinarySearchTwoElementArray() {
        int[] arr = {2, 9};

        assertEquals(0, Recursion.binarySearch(arr, 2));
        assertEquals(1, Recursion.binarySearch(arr, 9));
        assertEquals(-1, Recursion.binarySearch(arr, 1));
        assertEquals(-1, Recursion.binarySearch(arr, 5));
        assertEquals(-1, Recursion.binarySearch(arr, 10));
    }

    @Test
    void testBinarySearchNegativeValues() {
        int[] arr = {-100, -25, -7, -1, 0, 12};

        assertEquals(0, Recursion.binarySearch(arr, -100));
        assertEquals(3, Recursion.binarySearch(arr, -1));
        assertEquals(5, Recursion.binarySearch(arr, 12));
        assertEquals(-1, Recursion.binarySearch(arr, -50));
    }

    @Test
    void testBinarySearchDuplicateValues() {
        int[] arr = {1, 2, 2, 2, 5, 8};
        int index = Recursion.binarySearch(arr, 2);

        assertTrue(index >= 1 && index <= 3);
        assertEquals(2, arr[index]);

        index = Recursion.binarySearch(arr, 8);
        assertEquals(5, index);
        assertEquals(-1, Recursion.binarySearch(arr, 3));
    }

    @Test
    void testBinarySearchLargeSortedArray() {
        int[] arr = new int[1001];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i * 2;
        }

        assertEquals(0, Recursion.binarySearch(arr, 0));
        assertEquals(500, Recursion.binarySearch(arr, 1000));
        assertEquals(1000, Recursion.binarySearch(arr, 2000));
        assertEquals(-1, Recursion.binarySearch(arr, 1001));
    }
}
