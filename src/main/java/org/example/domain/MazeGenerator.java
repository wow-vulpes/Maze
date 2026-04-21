package org.example.domain;

import java.util.*;

import static org.example.domain.MazeConfig.MAX_SIZE;
import static org.example.domain.MazeConfig.MIN_SIZE;

/**
 * Генератор лабиринта на основе алгоритма Эллера.
 * <p>
 * Создаёт идеальный лабиринт (без циклов и с одним путём между любыми двумя клетками).
 */
public class MazeGenerator {
    // генератор случайных чисел для построения лабиринта
    private static final Random random = new Random();

    // утилитный класс — запрещаем создание экземпляров
    private MazeGenerator() {}

    /**
     * Генератор лабиринта на основе алгоритма Эллера.
     *
     * @param height количество клеток по вертикали (1–50)
     * @param width количество клеток по горизонтали (1–50)
     * @return двумерная матрица лабиринта (true — стена, false — проход)
     *
     * @throws IllegalArgumentException если height или width некорректны
     *
     * <pre>
     * boolean[][] maze = MazeGenerator.generateMaze(10, 10);
     * </pre>
     */
    public static boolean[][] generateMaze(int height, int width) {
        if (height < MIN_SIZE || width < MIN_SIZE || height > MAX_SIZE || width > MAX_SIZE) {
            throw new IllegalArgumentException("Invalid data");
        }

        int h = height * 2 + 1;
        int w = width * 2 + 1;

        boolean[][] maze = new boolean[h][w];

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                maze[i][j] = true;
            }
        }

        int[] sets = new int[width];
        int startSet = 1;

        for (int i = 0; i < width; i++) {
            sets[i] = startSet++;
        }

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                maze[2 * row + 1][2 * col + 1] = false;
            }

            for (int col = 0; col < width - 1/*боковые стенки остаются не трогаем*/; col++) {
                if (sets[col] != sets[col + 1] && random.nextBoolean()) {
                    maze[2 * row + 1][2 * col + 2] = false;

                    int oldSet = sets[col + 1];
                    int newSet = sets[col];

                    for (int i = 0; i < width; i++) {
                        if(sets[i] == oldSet) {
                            sets[i] = newSet;
                        }
                    }
                }
            }

            if (row == height - 1) {
                for (int col = 0; col < width - 1; col++) {
                    if (sets[col] != sets[col + 1]) {
                        maze[2 * row + 1][2 * col + 2] = false;

                        int oldSet = sets[col + 1];
                        int newSet = sets[col];
                        for (int i = 0; i < width; i++) {
                            if (sets[i] == oldSet) {
                                sets[i] = newSet;
                            }
                        }
                    }
                }
                break;
            }

            int[] nextRow = new int[width];

            Set<Integer> uniqueSet = new HashSet<>();
            for (int set: sets) uniqueSet.add(set);

            for (int s : uniqueSet) {
                List<Integer> cells = new ArrayList<>();

                for (int col = 0; col < width; col++) {
                    if (sets[col] == s) {
                        cells.add(col);
                    }
                }

                Collections.shuffle(cells, random);

                int connections = 1 + random.nextInt(cells.size());

                for (int i = 0; i < connections; i++) {
                    int col = cells.get(i);
                    maze[2 * row + 2][2 * col + 1] = false;
                    nextRow[col] = s;
                }
            }

            for (int col = 0; col < width; col++) {
                if (nextRow[col] == 0) {
                    nextRow[col] = startSet++;
                }
            }

            sets = nextRow;
        }
        return maze;
    }
}
