import org.example.domain.MazeFindPath;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.example.domain.MazeFindPath.findPath;
import static org.junit.jupiter.api.Assertions.*;

public class MazeFindPathTest {
    @Test
    void testMatrixNull(){
        NullPointerException thrown = assertThrows(
                NullPointerException.class,
                () -> findPath(null, 0, 0, 0, 0) // ← null matrix!
        );

        assertEquals("matrix cannot be null", thrown.getMessage());
    }

    @Test
    void testStartEqualsEnd(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };
        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 0,0, 0, 0);

        assertEquals(1, path.size());
        assertTrue(path.containsKey(0));
        assertArrayEquals(new int[]{1, 1}, path.get(0));
        assertFalse(path.containsKey(1));
    }

    @Test
    void testStartEnd(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };
        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 0,0, 1, 1);

        assertEquals(3, path.size());
        assertTrue(path.containsKey(0));
        assertTrue(path.containsKey(1));
        assertTrue(path.containsKey(2));
        assertFalse(path.containsKey(3));
        assertArrayEquals(new int[] {1, 1}, path.get(0));
        assertArrayEquals(new int[] {3, 1}, path.get(1));
        assertArrayEquals(new int[] {3, 3}, path.get(2));
    }

    @Test
    void test4(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 1, 1, 0,2);

        assertEquals(3, path.size());
        assertTrue(path.containsKey(0));
        assertTrue(path.containsKey(1));
        assertTrue(path.containsKey(2));
        assertFalse(path.containsKey(3));
        assertArrayEquals(new int[] {3, 3}, path.get(0));
        assertArrayEquals(new int[] {1, 3}, path.get(1));
        assertArrayEquals(new int[] {1, 5}, path.get(2));
    }

    @Test
    void test5(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, -1, 0, 2, 2);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test6(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 1, -1, 0, 2);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test7(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 1, 0, -2, 2);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test8(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 2, 0, 2, -1);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test9(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 5, 0, 2, 2);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test10(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 0, 5, 2, 2);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test11(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 0, 2, 5, 2);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test12(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true},
                {true, false, true, false, false, false, true},
                {true, false, true, false, true, true, true},
                {true, false, false, false, true, false, true},
                {true, false, true, false, true, false, true},
                {true, false, true, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 0, 2, 2, 5);

        assertEquals(0, path.size());
        assertFalse(path.containsKey(0));
        assertTrue(path.isEmpty());
    }

    @Test
    void test13(){
        boolean[][] matrix = {
                {true, true, true},
                {true, false, true},
                {true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 0, 0, 0, 0);

        assertEquals(1, path.size());
        assertTrue(path.containsKey(0));
        assertFalse(path.containsKey(1));
        assertArrayEquals(new int[] {1, 1}, path.get(0));
    }

    @Test
    void test14(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true},
                {true, false, true, false, true, false, true, false, false, false, true, false, false, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, true, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, false, false, false, false, true, false, true, false, true, false, true, false, false, false, true, false, true},
                {true, false, true, true, true, true, true, false, true, false, true, false, true, true, true, false, true, false, true, false, true},
                {true, false, false, false, false, false, true, false, false, false, true, false, true, false, false, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, true, true, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, false, false, true, false, false, false, true, false, true, false, true, false, true, false, true},
                {true, true, true, true, true, true, true, true, true, false, true, false, true, false, true, false, true, true, true, false, true},
                {true, false, true, false, false, false, false, false, false, false, true, false, false, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, true, true, true, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, false, false, true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true, true, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, false, false, true, false, false, false, true, false, false, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, true, true, true, true, true, true, false, true, true, true, false, true, true, true, true, true},
                {true, false, false, false, true, false, true, false, false, false, true, false, true, false, false, false, true, false, false, false, true},
                {true, false, true, false, true, false, true, false, true, true, true, false, true, true, true, false, true, true, true, false, true},
                {true, false, true, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 1, 8, 9, 1);

        int i = 0;
        for (; i < 18; i++){
            assertTrue(path.containsKey(i));
        }
        assertFalse(path.containsKey(i));

        assertArrayEquals(new int[] {3, 17}, path.get(0));
        assertArrayEquals(new int[] {3, 15}, path.get(1));
        assertArrayEquals(new int[] {5, 15}, path.get(2));
        assertArrayEquals(new int[] {7, 15}, path.get(3));
        assertArrayEquals(new int[] {9, 15}, path.get(4));
        assertArrayEquals(new int[] {11, 15}, path.get(5));
        assertArrayEquals(new int[] {13, 15}, path.get(6));
        assertArrayEquals(new int[] {13, 13}, path.get(7));
        assertArrayEquals(new int[] {11, 13}, path.get(8));
        assertArrayEquals(new int[] {11, 11}, path.get(9));
        assertArrayEquals(new int[] {13, 11}, path.get(10));
        assertArrayEquals(new int[] {15, 11}, path.get(11));
        assertArrayEquals(new int[] {17, 11}, path.get(12));
        assertArrayEquals(new int[] {19, 11}, path.get(13));
        assertArrayEquals(new int[] {19, 9}, path.get(14));
        assertArrayEquals(new int[] {19, 7}, path.get(15));
        assertArrayEquals(new int[] {19, 5}, path.get(16));
        assertArrayEquals(new int[] {19, 3}, path.get(17));

        assertEquals(18, path.size());
    }

    @Test
    void test15(){
        boolean[][] matrix = {
                {true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true},
                {true, false, true, false, true, false, true, false, false, false, true, false, false, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, true, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, false, false, false, false, true, false, true, false, true, false, true, false, false, false, true, false, true},
                {true, false, true, true, true, true, true, false, true, false, true, false, true, true, true, false, true, false, true, false, true},
                {true, false, false, false, false, false, true, false, false, false, true, false, true, false, false, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, true, true, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, false, false, true, false, false, false, true, false, true, false, true, false, true, false, true},
                {true, true, true, true, true, true, true, true, true, false, true, false, true, false, true, false, true, true, true, false, true},
                {true, false, true, false, false, false, false, false, false, false, true, false, false, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, true, true, true, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, false, false, true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true, true, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, false, false, true, false, false, false, true, false, false, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true, false, true},
                {true, false, true, false, true, true, true, true, true, true, true, false, true, true, true, false, true, true, true, true, true},
                {true, false, false, false, true, false, true, false, false, false, true, false, true, false, false, false, true, false, false, false, true},
                {true, false, true, false, true, false, true, false, true, true, true, false, true, true, true, false, true, true, true, false, true},
                {true, false, true, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true}
        };

        Map<Integer, int[]> path = MazeFindPath.findPath(matrix, 4, 5, 2, 6);

        int i = 0;
        for (; i < 16; i++){
            assertTrue(path.containsKey(i));
        }
        assertFalse(path.containsKey(i));

        assertEquals(16, path.size());

        assertArrayEquals(new int[] {9, 11}, path.get(0));
        assertArrayEquals(new int[] {7, 11}, path.get(1));
        assertArrayEquals(new int[] {7, 9}, path.get(2));
        assertArrayEquals(new int[] {9, 9}, path.get(3));
        assertArrayEquals(new int[] {11, 9}, path.get(4));
        assertArrayEquals(new int[] {13, 9}, path.get(5));
        assertArrayEquals(new int[] {13, 11}, path.get(6));
        assertArrayEquals(new int[] {11, 11}, path.get(7));
        assertArrayEquals(new int[] {11, 13}, path.get(8));
        assertArrayEquals(new int[] {13, 13}, path.get(9));
        assertArrayEquals(new int[] {13, 15}, path.get(10));
        assertArrayEquals(new int[] {11, 15}, path.get(11));
        assertArrayEquals(new int[] {9, 15}, path.get(12));
        assertArrayEquals(new int[] {7, 15}, path.get(13));
        assertArrayEquals(new int[] {5, 15}, path.get(14));
        assertArrayEquals(new int[] {5, 13}, path.get(15));
    }
}
