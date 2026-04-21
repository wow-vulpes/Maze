package org.example.presentation;

import org.example.service.MazeService;

import javax.swing.*;
import java.awt.*;

/**
 * Главный класс приложения, отвечающий за создание и отображение основного окна.
 * <p>
 * Инициализирует {@link JFrame}, настраивает его параметры и размещает
 * основные UI-компоненты:
 * <ul>
 *     <li>{@link MazePanel} — область отображения лабиринта</li>
 *     <li>{@link MenuPanel} — панель управления (кнопки генерации и загрузки)</li>
 * </ul>
 */
public class MainFrame {
    private MainFrame() {
    }

    /**
     * Главное окно приложения с панелями для отрисовки лабиринта.
     * <p>
     * Инициализирует {@link JFrame}, настраивает его параметры (layout, поведение при закрытии,
     * невозможность изменения размера), создаёт основные компоненты интерфейса:
     * панель отображения лабиринта {@link MazePanel} и панель управления {@code controlPanel}.
     * <p>
     * Размещает панели в окне с использованием {@link BorderLayout}:
     * <ul>
     *     <li>{@code NORTH} — панель управления</li>
     *     <li>{@code CENTER} — визуализация лабиринта</li>
     * </ul>
     * <p>
     * Автоматически подбирает размер окна с помощью {@code pack()},
     * центрирует его на экране и делает видимым.
     */
    public static void createAndShow() {
        JFrame frame = new JFrame("Maze Viewer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setResizable(false);

        MazePanel mazePanel = new MazePanel();
        MazeService service = new MazeService();

        JPanel controlPanel = MenuPanel.getJPanel(mazePanel, service);

        frame.add(controlPanel, BorderLayout.NORTH);
        frame.add(mazePanel, BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}


