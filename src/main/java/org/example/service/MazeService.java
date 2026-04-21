package org.example.service;

import org.example.datalayer.Loader;
import org.example.datalayer.Saver;
import org.example.domain.MazeFindPath;
import org.example.domain.MazeGenerator;
import org.example.presentation.MazePanel;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;

/**
 * Сервисный слой для работы с лабиринтом.
 * <p>
 * Объединяет операции генерации, загрузки, сохранения и поиска пути.
 */
public class MazeService {

    /**
     * Конструктор сервиса работы с лабиринтом.
     */
    public MazeService(){}

    /**
     * Генерирует новый лабиринт.
     *
     * @param height высота
     * @param width ширина
     * @return сгенерированный лабиринт
     */
    public boolean[][] generate(int height, int width) {
        return MazeGenerator.generateMaze(height, width);
    }

    /**
     * Загружает лабиринт из файла.
     *
     * @param path путь к файлу
     * @return лабиринт
     * @throws IOException при ошибке чтения
     */
    public boolean[][] load(Path path) throws IOException {
        return Loader.parseMazeFile(path);
    }

    /**
     * Сохраняет лабиринт в файл.
     *
     * @param maze лабиринт
     * @throws IOException при ошибке записи
     */
    public void save(boolean[][] maze) throws IOException {
        Saver.saveMazeToFile(maze);
    }

    /**
     * Генерирует лабиринт и сразу сохраняет его.
     *
     * @param height высота
     * @param width ширина
     * @return сгенерированный лабиринт
     * @throws IOException при ошибке сохранения
     */
    public boolean[][] generateAndSave(int height, int width) throws IOException {
        boolean[][] maze = generate(height, width);
        save(maze);
        return maze;
    }

    /**
     * Находит путь в лабиринте.
     *
     * @param maze лабиринт
     * @param y1 старт Y
     * @param x1 старт X
     * @param y2 цель Y
     * @param x2 цель X
     * @return путь (шаг → координаты)
     */
    public Map<Integer, int[]> findMazePath(boolean[][] maze, int y1, int x1, int y2, int x2) {
        return MazeFindPath.findPath(maze, y1, x1, y2, x2);
    }
}