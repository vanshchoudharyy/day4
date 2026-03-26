package day4;

class RatInMaze {

    public static boolean solveMaze(int[][] maze, int x, int y, int[][] path) {

        int n = maze.length;

        if (x == n - 1 && y == n - 1 && maze[x][y] == 0) {
            path[x][y] = 1;
            return true;
        }

        if (x >= 0 && y >= 0 && x < n && y < n && maze[x][y] == 0 && path[x][y] == 0) {

            path[x][y] = 1;

            if (solveMaze(maze, x, y + 1, path)) return true;
            if (solveMaze(maze, x + 1, y, path)) return true;
            if (solveMaze(maze, x, y - 1, path)) return true;
            if (solveMaze(maze, x - 1, y, path)) return true;

            path[x][y] = 0;
            return false;
        }

        return false;
    }

    public static void printPath(int[][] path) {
        for (int[] row : path) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] maze = {
                {0, 1, 0, 0},
                {0, 0, 0, 1},
                {1, 0, 1, 0},
                {0, 0, 0, 0}
        };

        int[][] path = new int[maze.length][maze.length];

        if (solveMaze(maze, 0, 0, path)) {
            printPath(path);
        } else {
            System.out.println("No path found");
        }
    }
}
