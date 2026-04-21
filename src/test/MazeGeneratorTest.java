package org.example.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedList;
import java.util.Queue;

class MazeGeneratorTest {
    @Test
    void incorrectSize_1(){
        int width = 0;
        int height = 0;

        assertThrows(IllegalArgumentException.class, () -> {
            MazeGenerator.generateMaze(height, width);
        });
    }

    @Test
    void incorrectSize_2(){
        int width = 60;
        int height = 60;

        assertThrows(IllegalArgumentException.class, () -> {
            MazeGenerator.generateMaze(height, width);
        });
    }

    @Test
    void correctSize() {
        int width = 50;
        int height = 50;

        boolean[][] maze = MazeGenerator.generateMaze(height, width);

        assertEquals(height * 2 + 1, maze.length);
        assertEquals(width * 2 + 1, maze[0].length);
    }

    @Test
    void outerWalls() {
        boolean[][] maze = MazeGenerator.generateMaze(5, 5);

        int height = maze.length;
        int width = maze[0].length;

        for (int i = 0; i < height; i++) {
            assertTrue(maze[i][0]);
            assertTrue(maze[i][width - 1]);
        }

        for (int j = 0; j < width; j++) {
            assertTrue(maze[0][j]);
            assertTrue(maze[height - 1][j]);
        }
    }

    @Test
    void containsPassages() {
        boolean[][] maze = MazeGenerator.generateMaze(5, 5);

        boolean hasEmptyCell = false;

        for (boolean[] row : maze) {
            for (boolean cell : row) {
                if (!cell) {
                    hasEmptyCell = true;
                    break;
                }
            }
        }

        assertTrue(hasEmptyCell, "Maze should contain passages");
    }

    @Test
    void mazeIsPassable() {
        int width = 10;
        int height = 10;

        boolean[][] maze = MazeGenerator.generateMaze(height, width);

        assertTrue(isPassable(maze), "Maze should be passable");
    }

    private boolean isPassable(boolean[][] maze) {
        int height = (maze.length - 1) / 2;
        int width = (maze[0].length - 1) / 2;

        boolean[][] visited = new boolean[height][width];
        Queue<int[]> queue = new LinkedList<>();

        queue.add(new int[]{0, 0});
        visited[0][0] = true;

        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];

            for (int[] d : directions) {
                int nextRow = row + d[0];
                int nextCol = col + d[1];

                if (nextRow < 0 || nextCol < 0 || nextRow >= height || nextCol >= width) {
                    continue;
                }

                int wallRow = row * 2 + 1 + d[0];
                int wallCol = col * 2 + 1 + d[1];

                if (!maze[wallRow][wallCol] && !visited[nextRow][nextCol]) {
                    visited[nextRow][nextCol] = true;
                    queue.add(new int[]{nextRow, nextCol});
                }
            }
        }

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (!visited[i][j]) {
                    return false;
                }
            }
        }

        return true;
    }

    @Test
    void noLoops() {
        int width = 20;
        int height = 20;

        boolean[][] maze = MazeGenerator.generateMaze(height, width);

        assertTrue(hasNoLoops(maze), "Maze shouldn't have isolations and loops");
    }

    // проверяем, дерево ли это
    private boolean hasNoLoops(boolean[][] maze) {
        int edgeCount = 0;

        int height = (maze.length - 1) / 2;
        int width = (maze[0].length - 1) / 2;

        boolean[][] visited = new boolean[height][width];
        Queue<int[]> queue = new LinkedList<>();

        queue.add(new int[]{0, 0});
        visited[0][0] = true;

        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];

            for (int[] d : directions) {
                int nextRow = row + d[0];
                int nextCol = col + d[1];

                if (nextRow < 0 || nextCol < 0 || nextRow >= height || nextCol >= width) {
                    continue;
                }

                int wallRow = row * 2 + 1 + d[0];
                int wallCol = col * 2 + 1 + d[1];

                if (!maze[wallRow][wallCol] && !visited[nextRow][nextCol]) {
                    visited[nextRow][nextCol] = true;
                    queue.add(new int[]{nextRow, nextCol});

                    edgeCount++;
                }
            }
        }

        int vertices = height * width;

        return edgeCount == vertices - 1;
    }
}