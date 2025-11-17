package FEBPROJECT.src.dinesh;

public class Demo {
    public static void main(String[] args) {
        int[][] grid = new int[2][3];

        // Assign some values manually
        grid[0][0] = 1;
        grid[0][1] = 2;
        grid[0][2] = 3;
        grid[1][0] = 4;
        grid[1][1] = 5;
        grid[1][2] = 6;

        // Print the grid
        System.out.println("--- 2x3 Numbers grid ---");
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.print(grid[row][col] + " ");
            }
            System.out.println(); // Only break line after finishing the entire row
        }
    }
}
