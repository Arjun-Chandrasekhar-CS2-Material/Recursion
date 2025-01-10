package recursion;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class RecursionTest {

    @Test
    void testPrintAsterisks() {
        // Redirect System.out to capture printed output
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(outContent));

        Recursion.printAsterisks(5);
        assertEquals("*****", outContent.toString().strip());

        outContent.reset();
        Recursion.printAsterisks(0);
        assertEquals("", outContent.toString().strip());

        System.setOut(System.out); // Reset System.out
    }

    @Test
    void testReverseArray() {
        Recursion recursion = new Recursion();

        int[] arr = {1, 2, 3, 4, 5};
        recursion.reverse(arr);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, arr);

        arr = new int[]{1, 2, 3, 4};
        recursion.reverse(arr);
        assertArrayEquals(new int[]{4, 3, 2, 1}, arr);

        arr = new int[]{1};
        recursion.reverse(arr);
        assertArrayEquals(new int[]{1}, arr);
    }

    @Test
    void testReverseString() {
        assertEquals("cba", Recursion.reverse("abc"));
        assertEquals("edcba", Recursion.reverse("abcde"));
        assertEquals("", Recursion.reverse(""));
        assertEquals("a", Recursion.reverse("a"));
    }

    @Test
    void testIsPalindrome() {
        assertTrue(Recursion.isPalindrome("racecar"));
        assertTrue(Recursion.isPalindrome("a"));
        assertTrue(Recursion.isPalindrome(""));
        assertFalse(Recursion.isPalindrome("hello"));
        assertFalse(Recursion.isPalindrome("ab"));
    }

    @Test
    void testPower() {
        assertEquals(1, Recursion.power(2, 0));
        assertEquals(2, Recursion.power(2, 1));
        assertEquals(4, Recursion.power(2, 2));
        assertEquals(27, Recursion.power(3, 3));
        assertEquals(1024, Recursion.power(2, 10));
    }

    @Test
    void testBinarySearch() {
        int[] arr = {1, 3, 5, 7, 9};

        assertEquals(0, Recursion.binarySearch(arr, 1));
        assertEquals(2, Recursion.binarySearch(arr, 5));
        assertEquals(4, Recursion.binarySearch(arr, 9));
        assertEquals(-1, Recursion.binarySearch(arr, 6));
        assertEquals(-1, Recursion.binarySearch(arr, 0));
        assertEquals(-1, Recursion.binarySearch(arr, 10));
    }
}
