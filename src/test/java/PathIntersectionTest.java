import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;

public class PathIntersectionTest {
    

    private List<int[]> createPath(int[][] points) {
        List<int[]> path = new ArrayList<>();    
        if (points != null) {
            for (int[] point : points) {
                path.add(point);
            }
        }
        return path;
    }

    private void assertPathEquals(List<int[]> expected, List<int[]> actual) {
        Assertions.assertEquals(expected.size(), actual.size(), "Path lengths differ");
        for (int i = 0; i < expected.size(); i++) {
            Assertions.assertArrayEquals(expected.get(i), actual.get(i), "Path points differ at index " + i);
        }
    }

    @Test
    public void testPartialOverlap() {
        List<int[]> pathA = createPath(new int[][]{{2,3}, {2,4}, {2,5}});
        List<int[]> pathB = createPath(new int[][]{{2,6}, {2,5}, {2,4}});
        
        PathIntersection pi = new PathIntersection(pathA, pathB);
        
        Assertions.assertEquals(2, pi.getSharedPathLength());
        List<int[]> expectedShared = createPath(new int[][]{{2,4}, {2,5}});
        
        assertPathEquals(expectedShared, pi.getSharedPath());

    }

    @Test
    public void testCompleteOverlap() {
        List<int[]> pathA = createPath(new int[][]{{1,1}, {1,2}, {1,3}});
        List<int[]> pathB = createPath(new int[][]{{1,1}, {1,2}, {1,3}});
        
        PathIntersection pi = new PathIntersection(pathA, pathB);
        
        Assertions.assertEquals(3, pi.getSharedPathLength());
        List<int[]> expectedShared = createPath(new int[][]{{1,1}, {1,2}, {1,3}});
        
        assertPathEquals(expectedShared, pi.getSharedPath());
    }

    @Test
    public void testNoOverlap() {
        List<int[]> pathA = createPath(new int[][]{{0,0}, {0,1}, {0,2}});
        List<int[]> pathB = createPath(new int[][]{{1,0}, {1,1}, {1,2}});

        PathIntersection pi = new PathIntersection(pathA, pathB);

        Assertions.assertEquals(0, pi.getSharedPathLength());
        Assertions.assertTrue(pi.getSharedPath().isEmpty());
    }

    @Test
    public void testEmptyPaths() {
        List<int[]> pathA = new ArrayList<>();
        List<int[]> pathB = createPath(new int[][] {{1,1}, {1,2}});
    
        PathIntersection pi = new PathIntersection(pathA, pathB);

        Assertions.assertEquals(0, pi.getSharedPathLength());
        Assertions.assertTrue(pi.getSharedPath().isEmpty());
    }

    @Test
    public void testDivergentPaths() {
        List<int[]> pathA = createPath(new int[][]{{1,1}, {2,2}, {3,3}, {4,4}});
        List<int[]> pathB = createPath(new int[][]{{1,1}, {2,5}, {3,6}, {4,4}});

        PathIntersection pi = new PathIntersection(pathA, pathB);

        Assertions.assertEquals(2, pi.getSharedPathLength());

        List<int[]> expectedShared = createPath(new int[][]{{1,1}, {4,4}});
        assertPathEquals(expectedShared, pi.getSharedPath());
    }
    
}
