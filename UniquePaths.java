public class UniquePaths {

    public int uniquePaths(int m, int n) {
        return countPaths(0, 0, m, n);
    }

    // Helper recursive function to count paths
    private int countPaths(int i, int j, int m, int n) {
    	
    	System.out.println(" countPaths:  " + "   i: " + i + "  j:  " + j + "  m:  " + m + "   n:  " + n);
    	
        // If the current position is out of bounds, return 0
        if (i >= m || j >= n) {
            return 0;
        }

        // If the current position is the bottom-right corner, return 1
        if (i == m - 1 && j == n - 1) {
            return 1;
        }

        // Recursively count paths to the right and down
        int rightPaths = countPaths(i, j + 1, m, n);
        System.out.println(" rightPaths:  " + rightPaths);
        int downPaths = countPaths(i + 1, j, m, n);
        System.out.println(" downPaths:  " + downPaths);

        return rightPaths + downPaths;
    }

    public static void main(String[] args) {
        UniquePaths solution = new UniquePaths();
        int m = 3;
        int n = 3;
        System.out.println("Number of unique paths: " + solution.uniquePaths(m, n)); // Output: 6
    }
}