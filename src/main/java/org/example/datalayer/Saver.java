package org.example.datalayer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Класс для сохранения лабиринта в файл.
 * <p>
 * Отвечает за:
 * <ul>
 *     <li>преобразование лабиринта в текстовый формат</li>
 *     <li>запись данных в файл</li>
 * </ul>
 * <p>
 * Сохраняет лабиринт в директорию {@code saves}, расположенную в корне проекта.
 */
public class Saver {
    private Saver() {}

    /**
     * Сохраняет лабиринт в файл.
     *
     * <p>
     * Лабиринт преобразуется в текстовый формат и записывается в файл
     * {@code saves/maze.txt} в корне проекта.
     *
     * @param maze матрица лабиринта (true — стена, false — проход)
     * @throws IOException если произошла ошибка записи файла
     */
    public static void saveMazeToFile(boolean[][] maze) throws IOException {
        String result = convertBooleanToString(maze);
        try {
            Path base = Paths.get(System.getProperty("user.dir"));
            Path path = base.resolve("saves").resolve("maze.txt");
            Files.createDirectories(path.getParent());
            Files.writeString(path, result);
        } catch (IOException e){
            throw new IOException("Failed to save maze", e);
        }
    }

    /**
     * Преобразует лабиринт в строковое представление для сохранения в файл.
     *
     * <p>
     * Формат:
     * <ul>
     *     <li>первая строка — ширина и высота</li>
     *     <li>далее — горизонтальные стены</li>
     *     <li>затем — вертикальные стены</li>
     * </ul>
     *
     * @param maze матрица лабиринта
     * @return строковое представление лабиринта
     */
    private static String convertBooleanToString(boolean[][] maze) {
        StringBuilder sb = new StringBuilder();
        int width = maze[0].length / 2;
        int height = maze.length / 2;
        // добавил ширину и высоту
        sb.append(width).append(" ").append(height).append("\n");

        // добавляем стенки по горизонтали
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                // добавляем 1/0 в зависимости от того, есть ли стенка
                if (maze[row * 2 + 1][col * 2 + 2]) {
                    sb.append(1);
                } else {
                    sb.append(0);
                }
                sb.append(" "); // да, будет пробел в конце. Но мы используем regex, так что пусть будет
            }
            sb.append("\n");
        }

        sb.append("\n");
        // добавляем стенки по вертикали
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (maze[row * 2 + 2][col * 2 + 1]) {
                    sb.append(1);
                } else {
                    sb.append(0);
                }
                sb.append(" ");
            }
            sb.append("\n");
        }

        return String.valueOf(sb);
    }
}
