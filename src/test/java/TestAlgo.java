import com.eval.algo.Challenge;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestAlgo {


    @Test
    public void testEmptyArray(){

        int [] arr = new int[]{};
        Assertions.assertFalse(Challenge.exists(1, arr));
    }


    @Test
    public void testSimpleArray(){
        int [] arr = new int[]{1,3,9,8,2};
        Assertions.assertTrue(Challenge.exists(11, arr));
    }

    @Test
    public void testLargeArray(){
        int [] arr = new int[]{91, 88, 50, 41, 82, 96, 65, 68, 59, 46, 28, 5, 75, 87, 51, 85, 21, 30, 13, 71, 22, 31, 35,
                37, 95, 77, 94, 14, 81, 47, 2, 66, 86, 32, 79,100, 23, 69, 84, 60, 74, 99, 27, 62, 20, 34, 33, 76, 42, 4,
                8, 53, 78, 44, 38, 57, 64, 83, 29, 89, 63, 40, 11, 9, 52, 73, 49, 72, 36, 92, 43, 25, 39, 6, 67, 3, 55, 61,
                58, 54, 17, 48, 26, 18, 90, 24, 97, 19, 93, 12, 70, 98, 16, 1, 7, 56, 15, 10, 45, 80};
        Assertions.assertTrue(Challenge.exists(7, arr));
    }

    @Test
    public void testEmptyGrid(){
        char [][] grid = new char[][]{};
        Assertions.assertFalse(Challenge.isThereAWay(grid));
    }

    @Test
    public void testSmallGrid(){
        char [][] grid = new char[][]{{'S', 'S', 'X'},
                                      {'X', 'S', 'S'},
                                      {'S', 'S', 'G'}};
        Assertions.assertTrue(Challenge.isThereAWay(grid));
    }

    @Test
    public void testInaccessibleGrid(){
        char [][] grid = new char[][]{{'S', 'S', 'X'},
                {'X', 'X', 'X'},
                {'S', 'X', 'G'}};
        Assertions.assertFalse(Challenge.isThereAWay(grid));
    }

    @Test
    public void testSmallGrid2(){
        char [][] grid = new char[][]{{'S', 'S', 'X'},
                {'X', 'G', 'S'},
                {'S', 'S', 'S'}};
        Assertions.assertTrue(Challenge.isThereAWay(grid));
    }
}
