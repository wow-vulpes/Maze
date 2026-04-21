package org.example.datalayer;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Класс для загрузки лабиринта из файловой системы.
 * <p>
 * Относится к слою доступа к данным (datalayer) и отвечает за:
 * <ul>
 *     <li>чтение данных из файла</li>
 *     <li>парсинг содержимого в структуру {@code boolean[][]}</li>
 *     <li>валидацию входных данных</li>
 * </ul>
 * <p>
 * Формат файла предполагает представление лабиринта в текстовом виде,
 * где каждая строка соответствует строке матрицы.
 * <p>
 * {@code true} — стена, {@code false} — проход.
 * <p>
 * Класс утилитный — создание экземпляров запрещено.
 */
public class Loader {
    private Loader() {
    }

    /**
     * Загружает лабиринт из файла.
     * <p>
     * Файл должен содержать размеры лабиринта и его представление в текстовом виде.
     * Формат:
     * <ul>
     *     <li>первая строка — ширина и высота</li>
     *     <li>далее две части описания стен (горизонтальные и вертикальные)</li>
     * </ul>
     *
     * Значения:
     * <ul>
     *     <li>"1" — стена</li>
     *     <li>"0" — проход</li>
     * </ul>
     *
     * @param path путь к файлу с лабиринтом
     * @return матрица лабиринта (true — стена, false — проход)
     * @throws IOException если произошла ошибка чтения файла
     */
    public static boolean[][] parseMazeFile(Path path) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path)){
            String line = br.readLine();
            String[] size = line.split("\\s++");

            int width = Integer.parseInt(size[0]);
            int height = Integer.parseInt(size[1]);

            boolean[][] maze = new boolean[height * 2 + 1][width * 2 + 1];

            for (int row = 0; row < maze.length; row++) {
                for (int col = 0; col < maze[0].length; col++) {
                    if (row == 0 || col == 0 || row == maze.length - 1 || col == maze[0].length - 1) {
                        maze[row][col] = true;
                    }
                }
            }

            for (int row = 0; row < height; row++) {
                line = br.readLine();
                String[] string = line.split("\\s+");

                for (int col = 0; col < width; col++) {
                    String symbol = string[col];
                    if (symbol.equals("1")) {
                        maze[row * 2 + 1][col * 2 + 2] = true;
                    }
                }
            }
            System.out.println();
            br.readLine();

            for (int row = 0; row < height; row++) {
                line = br.readLine();
                String[] string = line.split("\\s+");

                for (int col = 0; col < width; col++) {
                    String symbol = string[col];
                    if (symbol.equals("1")) {
                        maze[row * 2 + 2][col * 2 + 1] = true;
                    }
                }
            }

            return maze;
        }

    }
}