package org.example.presentation;

import org.example.service.MazeService;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/**
 * Панель управления (UI-слой) для работы с лабиринтом.
 * <p>
 * Отвечает за создание кнопок и обработку пользовательских действий:
 * генерация лабиринта, загрузка из файла и поиск пути.
 */
public class MenuPanel {

    private MenuPanel() {}

    /**
     * Создаёт панель управления с кнопками:
     * генерация лабиринта, загрузка и поиск пути.
     *
     * @param mazePanel панель отображения лабиринта
     * @param service сервис работы с лабиринтом
     * @return JPanel с элементами управления
     */
    protected static JPanel getJPanel(MazePanel mazePanel, MazeService service) {
        JPanel controlPanel = new JPanel();

        JButton buttonNewMaze = new JButton("New Maze");
        JButton buttonLoadFromFile = new JButton("Load From File");
        JButton buttonFindPath = new JButton("Find Path");

        buttonNewMaze.addActionListener(e -> {
            Dimension size = SizeDialog.showSizeDialog();
            if (size == null) {
                return;
            }

            try {
                boolean[][] newMaze = service.generateAndSave(size.height, size.width);
                mazePanel.setMaze(newMaze);
                mazePanel.setPath(null);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(mazePanel, ex.getMessage(),
                        "Save error", JOptionPane.WARNING_MESSAGE);
            }
        });

        buttonLoadFromFile.addActionListener(e -> loadMazeFromFile(mazePanel, service));

        buttonFindPath.addActionListener(e -> {
            boolean[][] maze = mazePanel.getMaze();
            if (maze == null) {
                JOptionPane.showMessageDialog(mazePanel,
                        "First, create or upload a maze",
                        "No maze",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int height = (maze.length - 1) / 2;
            int width = (maze[0].length - 1) / 2;

            int[] coords = PathDialog.showPathDialog(height, width);
            if (coords == null) {
                return;
            }

            Map<Integer, int[]> path =
                    service.findMazePath(maze, coords[0], coords[1], coords[2], coords[3]);
            mazePanel.setPath(path);
        });

        controlPanel.add(buttonNewMaze);
        controlPanel.add(buttonLoadFromFile);
        controlPanel.add(buttonFindPath);

        return controlPanel;
    }

    /**
     * Загружает лабиринт из файла через диалог выбора файла.
     *
     * @param panel панель отображения лабиринта
     * @param service сервис загрузки лабиринта
     */
    private static void loadMazeFromFile(MazePanel panel, MazeService service) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        if (chooser.showOpenDialog(panel) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        try {
            boolean[][] maze = service.load(file.toPath());
            panel.setMaze(maze);
            panel.setPath(null);
        } catch (IllegalArgumentException | IOException e) {
            JOptionPane.showMessageDialog(panel, e.getMessage(),
                    "Invalid data", JOptionPane.WARNING_MESSAGE);
        }
    }
}