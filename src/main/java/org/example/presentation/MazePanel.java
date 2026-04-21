package org.example.presentation;

import javax.swing.*;
import java.awt.*;
import java.io.Serial;
import java.util.Map;

/**
 * Панель отображения лабиринта и пути решения.
 * <p>
 * Отвечает за визуализацию лабиринта и найденного пути.
 */
public class MazePanel extends JPanel {

    @Serial
    private static final long serialVersionUID = 1L;

    /** Матрица лабиринта (структура стен и проходов). */
    private boolean[][] maze;

    /** Путь решения (шаг → координаты [row, col]). */
    private transient Map<Integer, int[]> path;

    /** Размер панели (квадрат). */
    private static final int FIELD_SIZE = 500;

    /** Толщина стен лабиринта. */
    private static final int WALL_THICKNESS = 2;

    /** Цвет стен. */
    private static final Color WALL_COLOR = Color.BLACK;

    /** Цвет проходов. */
    private static final Color PASSAGE_COLOR = Color.WHITE;

    /** Цвет пути. */
    private static final Color PATH_COLOR = Color.RED;

    /**
     * Создаёт панель фиксированного размера для отображения лабиринта.
     */
    @SuppressWarnings("this-escape")
    protected MazePanel() {
        setPreferredSize(new Dimension(FIELD_SIZE, FIELD_SIZE));
    }

    /**
     * Устанавливает лабиринт и запускает перерисовку.
     *
     * @param maze матрица лабиринта
     * @throws IllegalArgumentException если лабиринт пустой или некорректный
     */
    protected void setMaze(boolean[][] maze) {
        if (maze.length == 0 || maze[0].length == 0) {
            throw new IllegalArgumentException("Invalid data");
        }
        this.maze = maze;
        repaint();
    }

    /**
     * Устанавливает путь и обновляет отображение.
     *
     * @param path путь (шаг → координаты [row, col])
     */
    protected void setPath(Map<Integer, int[]> path) {
        this.path = path;
        repaint();
    }

    /**
     * Возвращает текущий лабиринт.
     *
     * @return матрица лабиринта
     */
    protected boolean[][] getMaze() {
        return maze;
    }

    /**
     * Перерисовывает компонент.
     * <p>
     * Отображает:
     * <ul>
     *     <li>стены</li>
     *     <li>проходы</li>
     *     <li>путь (если задан)</li>
     * </ul>
     *
     * @param g графический контекст
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (maze == null) return;

        int rows = maze.length;
        int cols = maze[0].length;

        int cellRows = (rows - 1) / 2;
        int cellCols = (cols - 1) / 2;

        int cellWidth = (FIELD_SIZE - (cellCols + 1) * WALL_THICKNESS) / cellCols;
        int cellHeight = (FIELD_SIZE - (cellRows + 1) * WALL_THICKNESS) / cellRows;

        g.setColor(WALL_COLOR);
        g.fillRect(0, 0, FIELD_SIZE, FIELD_SIZE);

        g.setColor(PASSAGE_COLOR);

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (!maze[row][col]) {
                    int x, y, w, h;
                    int positionByRow = row / 2;
                    int positionByCol = col / 2;

                    // клетка
                    if (row % 2 == 1 && col % 2 == 1) {
                        x = WALL_THICKNESS + positionByCol * (cellWidth + WALL_THICKNESS);
                        y = WALL_THICKNESS + positionByRow * (cellHeight + WALL_THICKNESS);
                        w = cellWidth;
                        h = cellHeight;

                        // горизонтальный проход
                    } else if (row % 2 == 1) {
                        x = positionByCol * (cellWidth + WALL_THICKNESS);
                        y = WALL_THICKNESS + positionByRow * (cellHeight + WALL_THICKNESS);
                        w = WALL_THICKNESS;
                        h = cellHeight;

                        // вертикальный проход
                    } else if (col % 2 == 1) {
                        x = WALL_THICKNESS + positionByCol * (cellWidth + WALL_THICKNESS);
                        y = positionByRow * (cellHeight + WALL_THICKNESS);
                        w = cellWidth;
                        h = WALL_THICKNESS;
                    } else {
                        continue;
                    }

                    g.fillRect(x, y, w, h);
                }
            }
        }

        if (path != null) {
            paintPath(g, cellWidth, cellHeight);
        }
    }

    /**
     * Отрисовывает путь поверх лабиринта.
     *
     * @param g графический контекст
     * @param cellWidth ширина клетки
     * @param cellHeight высота клетки
     */
    private void paintPath(Graphics g, int cellWidth, int cellHeight) {
        Graphics2D g2 = (Graphics2D) g;

        g2.setColor(PATH_COLOR);
        g2.setStroke(new BasicStroke(2));

        int prevX = -1;
        int prevY = -1;

        for (int[] cell : path.values()) {
            int row = cell[0];
            int col = cell[1];

            int positionByRow = row / 2;
            int positionByCol = col / 2;

            int x, y;

            if (row % 2 == 1 && col % 2 == 1) {
                x = WALL_THICKNESS + positionByCol * (cellWidth + WALL_THICKNESS) + cellWidth / 2;
                y = WALL_THICKNESS + positionByRow * (cellHeight + WALL_THICKNESS) + cellHeight / 2;

            } else if (row % 2 == 1) {
                x = positionByCol * (cellWidth + WALL_THICKNESS);
                y = WALL_THICKNESS + positionByRow * (cellHeight + WALL_THICKNESS) + cellHeight / 2;

            } else if (col % 2 == 1) {
                x = WALL_THICKNESS + positionByCol * (cellWidth + WALL_THICKNESS) + cellWidth / 2;
                y = positionByRow * (cellHeight + WALL_THICKNESS);

            } else {
                continue;
            }

            if (prevX != -1 && prevY != -1) {
                g2.drawLine(prevX, prevY, x, y);
            }

            prevX = x;
            prevY = y;
        }
    }
}